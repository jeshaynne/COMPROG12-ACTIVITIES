/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */


package com.mycompany.jorolanflappy;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;

public class JOROLANFLAPPY extends JPanel implements ActionListener, KeyListener {

    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int GROUND_HEIGHT = 80;
    private static final int BIRD_SIZE = 30;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 165;

    private final Timer timer = new Timer(16, this);
    private final Random random = new Random();
    private final ArrayList<Pipe> pipes = new ArrayList<>();

    private double birdX = 170;
    private double birdY = 250;
    private double birdVelocity = 0;

    private int score = 0;
    private int frameCount = 0;

    private boolean started = false;
    private boolean gameOver = false;

    public JOROLANFLAPPY() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setFocusable(true);
        addKeyListener(this);
        timer.start();
    }

    private void resetGame() {
        birdY = 250;
        birdVelocity = 0;
        score = 0;
        frameCount = 0;
        pipes.clear();
        started = false;
        gameOver = false;
    }

    private void flap() {
        if (gameOver) {
            resetGame();
        }

        started = true;
        birdVelocity = -9.0;
    }

    private void addPipe() {
        int minimumTop = 70;
        int maximumTop = HEIGHT - GROUND_HEIGHT - PIPE_GAP - 70;

        int topHeight = minimumTop
                + random.nextInt(maximumTop - minimumTop + 1);

        pipes.add(new Pipe(WIDTH, topHeight));
    }

    private void updateGame() {
        if (!started || gameOver) {
            return;
        }

        // Bird movement and gravity
        birdVelocity += 0.55;
        birdY += birdVelocity;

        // Generate pipes
        frameCount++;

        if (frameCount % 95 == 0) {
            addPipe();
        }

        // Move pipes and update score
        Iterator<Pipe> iterator = pipes.iterator();

        while (iterator.hasNext()) {
            Pipe pipe = iterator.next();
            pipe.x -= 4;

            if (!pipe.counted && pipe.x + PIPE_WIDTH < birdX) {
                score++;
                pipe.counted = true;
            }

            if (pipe.x + PIPE_WIDTH < 0) {
                iterator.remove();
            }
        }

        // Check collision with the ground and ceiling
        if (birdY < 0
                || birdY + BIRD_SIZE > HEIGHT - GROUND_HEIGHT) {
            gameOver = true;
        }

        // Bird collision rectangle
        Rectangle birdBounds = new Rectangle(
                (int) birdX,
                (int) birdY,
                BIRD_SIZE,
                BIRD_SIZE
        );

        // Check collision with pipes
        for (Pipe pipe : pipes) {
            Rectangle topPipe = new Rectangle(
                    pipe.x, 0, PIPE_WIDTH, pipe.topHeight
            );

            int bottomY = pipe.topHeight + PIPE_GAP;

            Rectangle bottomPipe = new Rectangle(
                    pipe.x,
                    bottomY,
                    PIPE_WIDTH,
                    HEIGHT - GROUND_HEIGHT - bottomY
            );

            if (birdBounds.intersects(topPipe)
                    || birdBounds.intersects(bottomPipe)) {
                gameOver = true;
                break;
            }
        }
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);

        Graphics2D g = (Graphics2D) graphics.create();

        g.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
        );

        // Sky
        g.setColor(new Color(135, 206, 235));
        g.fillRect(0, 0, WIDTH, HEIGHT);

        // Clouds
        g.setColor(Color.WHITE);
        g.fillOval(90, 80, 80, 35);
        g.fillOval(130, 60, 85, 55);
        g.fillOval(610, 120, 100, 40);
        g.fillOval(650, 95, 80, 55);

        // Pipes
        for (Pipe pipe : pipes) {
            drawPipe(g, pipe);
        }

        // Ground
        g.setColor(new Color(222, 184, 92));
        g.fillRect(
                0, HEIGHT - GROUND_HEIGHT,
                WIDTH, GROUND_HEIGHT
        );

        g.setColor(new Color(80, 170, 70));
        g.fillRect(
                0, HEIGHT - GROUND_HEIGHT,
                WIDTH, 14
        );

        // Bird
        g.setColor(new Color(255, 220, 40));
        g.fillOval(
                (int) birdX, (int) birdY,
                BIRD_SIZE, BIRD_SIZE
        );

        // Bird eye
        g.setColor(Color.BLACK);
        g.fillOval(
                (int) birdX + 20,
                (int) birdY + 7,
                5, 5
        );

        // Bird beak
        g.setColor(new Color(245, 130, 30));
        g.fillRect(
                (int) birdX + 25,
                (int) birdY + 17,
                12, 6
        );

        // Score
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 32));

        String scoreText = "Score: " + score;
        int scoreWidth = g.getFontMetrics()
                .stringWidth(scoreText);

        g.drawString(
                scoreText,
                (WIDTH - scoreWidth) / 2,
                50
        );

        // Game messages
        g.setFont(new Font("Arial", Font.BOLD, 22));

        if (!started && !gameOver) {
            drawCentered(g, "PRESS SPACE TO START", HEIGHT / 2);
        } else if (gameOver) {
            drawCentered(g, "GAME OVER", HEIGHT / 2 - 20);

            g.setFont(new Font("Arial", Font.PLAIN, 18));

            drawCentered(
                    g,
                    "Press SPACE to restart",
                    HEIGHT / 2 + 20
            );
        }

        g.dispose();
    }

    private void drawCentered(Graphics2D g, String text, int y) {
        int width = g.getFontMetrics().stringWidth(text);

        g.drawString(
                text,
                (WIDTH - width) / 2,
                y
        );
    }

    private void drawPipe(Graphics2D g, Pipe pipe) {
        g.setColor(new Color(40, 170, 70));

        // Top pipe
        g.fillRect(
                pipe.x, 0,
                PIPE_WIDTH, pipe.topHeight
        );

        // Bottom pipe
        int bottomY = pipe.topHeight + PIPE_GAP;

        g.fillRect(
                pipe.x,
                bottomY,
                PIPE_WIDTH,
                HEIGHT - GROUND_HEIGHT - bottomY
        );

        // Pipe outlines
        g.setColor(new Color(25, 120, 45));

        g.drawRect(
                pipe.x, 0,
                PIPE_WIDTH, pipe.topHeight
        );

        g.drawRect(
                pipe.x,
                bottomY,
                PIPE_WIDTH,
                HEIGHT - GROUND_HEIGHT - bottomY
        );
    }

    @Override
    public void actionPerformed(ActionEvent event) {
        updateGame();
        repaint();
    }

    @Override
    public void keyPressed(KeyEvent event) {
        if (event.getKeyCode() == KeyEvent.VK_SPACE) {
            flap();
        }
    }

    @Override
    public void keyReleased(KeyEvent event) {
        // No action needed
    }

    @Override
    public void keyTyped(KeyEvent event) {
        // No action needed
    }

    private static class Pipe {
        int x;
        int topHeight;
        boolean counted;

        Pipe(int x, int topHeight) {
            this.x = x;
            this.topHeight = topHeight;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame(
                    "Flappy Bird - Java NetBeans"
            );

            FlappyBird game = new FlappyBird();

            frame.setDefaultCloseOperation(
                    JFrame.EXIT_ON_CLOSE
            );

            frame.setResizable(false);
            frame.setContentPane(game);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);

            game.requestFocusInWindow();
        });
    }
}

