package Modelos;

import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Color;
import java.awt.Font;
import java.awt.Shape;
import java.awt.BasicStroke;
import java.awt.TexturePaint;
import java.awt.RenderingHints;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.font.GlyphVector;
import java.awt.geom.AffineTransform;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;
import javax.swing.JPanel;

public class MenuFase extends JPanel {
	private MenuListener listener;
	private Font horrifyingFont;
	private Font pixelFont;
	private BufferedImage woodTexture;
	private TexturePaint woodPaint;
	private int selectedOption = 0; // 0 = JOGAR, 1 = SAIR

	public MenuFase(MenuListener listener) {
		this.listener = listener;
		setFocusable(true);
		

		// Load custom horror font (prefer italic variant if present)
		try {
			// Prefer fonts inside res/fontes/fonte titulo first
			File italicRes = new File("res/fontes/fonte titulo/Horrors Italic.ttf");
			File regularRes = new File("res/fontes/fonte titulo/Horrors.ttf");
			// Fallback to fonts/ directory if user placed there
			File italicAlt = new File("fonts/horrors/Horrors Italic.ttf");
			File regularAlt = new File("fonts/horrors/Horrors.ttf");

			File chosen = null;
			if (italicRes.exists()) chosen = italicRes;
			else if (regularRes.exists()) chosen = regularRes;
			else if (italicAlt.exists()) chosen = italicAlt;
			else chosen = regularAlt;

			horrifyingFont = Font.createFont(Font.TRUETYPE_FONT, chosen).deriveFont(100f);
		} catch (Exception e) {
			horrifyingFont = new Font("Arial", Font.BOLD | Font.ITALIC, 100);
		}
		
		// Load pixel font for menu options (prefer res/fontes/fonte opções menu)
		try {
			File pixelRes = new File("res/fontes/fonte opções menu/Pixelate-Regular.ttf");
			File pixelAlt = new File("fonts/pixelate_2/Pixelate-Regular.ttf");
			File chosen = pixelRes.exists() ? pixelRes : pixelAlt;
			pixelFont = Font.createFont(Font.TRUETYPE_FONT, chosen).deriveFont(48f);
		} catch (Exception e) {
			pixelFont = new Font("Arial", Font.BOLD, 48);
		}

		// Load wood texture for title (placed under res/texturas)
		try {
			File altTex = new File("res/texturas/wooden-texture.jpg");
			File defTex = new File("res/texturas/wood-material-background-wallpaper-texture-concept.jpg");
			File chosenTex = altTex.exists() ? altTex : defTex;
			woodTexture = ImageIO.read(chosenTex);
			Rectangle2D anchor = new Rectangle2D.Double(0, 0, woodTexture.getWidth(), woodTexture.getHeight());
			woodPaint = new TexturePaint(woodTexture, anchor);
		} catch (Exception e) {
			woodTexture = null;
			woodPaint = null; // fallback handled in paint
		}
		
		// Add keyboard listener for navigation
		addKeyListener(new KeyAdapter() {
			@Override
			public void keyPressed(KeyEvent e) {
				int key = e.getKeyCode();
				
				// Navigate up (W or UP arrow)
				if (key == KeyEvent.VK_W || key == KeyEvent.VK_UP) {
					selectedOption--;
					if (selectedOption < 0) selectedOption = 1; // Wrap to last option
					repaint();
				}
				
				// Navigate down (S or DOWN arrow)
				else if (key == KeyEvent.VK_S || key == KeyEvent.VK_DOWN) {
					selectedOption++;
					if (selectedOption > 1) selectedOption = 0; // Wrap to first option
					repaint();
				}
				
				// Select option (ENTER or SPACE)
				else if (key == KeyEvent.VK_ENTER || key == KeyEvent.VK_SPACE) {
					if (listener != null) {
						if (selectedOption == 0) {
							listener.onStartGame();
						} else if (selectedOption == 1) {
							listener.onExit();
						}
					}
				}
			}
		});
		
		// Add mouse listener for clicking options
		addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				int centerX = getWidth() / 2;
				int startY = getHeight() / 2 + 120; // Same offset as rendering
				
				// JOGAR button (first option)
				if (e.getX() >= centerX - 150 && e.getX() <= centerX + 150 && 
				    e.getY() >= startY + 10 && e.getY() <= startY + 60) {
					if (selectedOption == 0 && listener != null) {
						// Second click - execute action
						listener.onStartGame();
					} else {
						// First click - just select
						selectedOption = 0;
						repaint();
					}
				}
				
				// SAIR button (second option)
				else if (e.getX() >= centerX - 150 && e.getX() <= centerX + 150 && 
				         e.getY() >= startY + 80 && e.getY() <= startY + 130) {
					if (selectedOption == 1 && listener != null) {
						// Second click - execute action
						listener.onExit();
					} else {
						// First click - just select
						selectedOption = 1;
						repaint();
					}
				}
			}
		});
	}

	@Override
	public void paint(Graphics g) {
		Graphics2D graficos = (Graphics2D) g;
		graficos.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		graficos.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

		graficos.setColor(Color.BLACK);
		graficos.fillRect(0, 0, getWidth(), getHeight());

		// Title with texture fill (wood) and shadow/outline
		String title = "The Blue Bellow";
		int titleX = getWidth() / 2 - 340; // moved slightly left to better center
		int titleY = 120;
		graficos.setFont(horrifyingFont);

		// Build text shape
		GlyphVector gv = horrifyingFont.createGlyphVector(graficos.getFontRenderContext(), title);
		Shape textShape = gv.getOutline(titleX, titleY);

		// Shadow
		Shape shadowShape = AffineTransform.getTranslateInstance(4, 4).createTransformedShape(textShape);
		graficos.setColor(new Color(60, 35, 15));
		graficos.fill(shadowShape);

		// Fill with wood texture if available, else wood-like color
		if (woodPaint != null) {
			graficos.setPaint(woodPaint);
			graficos.fill(textShape);
		} else {
			graficos.setColor(new Color(139, 90, 43));
			graficos.fill(textShape);
		}

		// Outline for better readability
		graficos.setColor(new Color(50, 28, 12));
		graficos.setStroke(new BasicStroke(3f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
		graficos.draw(textShape);
		
		// Draw menu options
		int centerX = getWidth() / 2;
		int startY = getHeight() / 2 + 120; // moved down more
		graficos.setFont(pixelFont);
		
		// JOGAR
		if (selectedOption == 0) {
			graficos.setColor(new Color(180, 120, 70)); // Highlighted brown (lighter wood)
			graficos.drawString("> JOGAR <", centerX - 100, startY + 40);
		} else {
			graficos.setColor(Color.WHITE); // Default white
			graficos.drawString("JOGAR", centerX - 60, startY + 40);
		}
		
		// SAIR
		if (selectedOption == 1) {
			graficos.setColor(new Color(180, 120, 70)); // Highlighted brown (lighter wood)
			graficos.drawString("> SAIR <", centerX - 85, startY + 110);
		} else {
			graficos.setColor(Color.WHITE); // Default white
			graficos.drawString("SAIR", centerX - 40, startY + 110);
		}
		
		g.dispose();
	}

	public interface MenuListener {
		void onStartGame();
		void onExit();
	}
}


