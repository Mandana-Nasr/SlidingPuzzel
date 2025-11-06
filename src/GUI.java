import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class GUI {
    int[] tileNumbers = new int[16];
    JButton[] buttonsIndex = new JButton[16];
    private Logik logik;
    boolean result;


    public GUI() {


        //Skapar huvudfönstret
        JFrame frame = new JFrame("Sliding puzzel");
        frame.setSize(600, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        //Skapar spelyta
        JPanel panel = new JPanel();
        panel.setBackground(Color.ORANGE);
        panel.setLayout(new GridLayout(4, 4));
        frame.add(panel, BorderLayout.CENTER);

        Random rand = new Random();
        int randomNumber;

        for (int i = 0; i < 15; i++) {
            boolean alreadyExists;
            do {
                randomNumber = rand.nextInt(15) + 1;
                alreadyExists = false;

                for (int j = 0; j < i; j++) {
                    if (tileNumbers[j] == randomNumber) {
                        alreadyExists = true;
                        break;
                    }
                }
            } while (alreadyExists);
            tileNumbers[i] = randomNumber;
        }
        tileNumbers[15] = 0;
        logik = new Logik(tileNumbers);
        for (int i = 0; i < 16; i++) {
            JButton button;
            if (tileNumbers[i] == 0) {
                button = new JButton("");
                button.setBackground(Color.BLACK);

            } else {
                button = new JButton(String.valueOf(tileNumbers[i]));
                if (i % 2 == 0) {
                    button.setBackground(Color.YELLOW);
                } else {
                    button.setBackground(Color.ORANGE);
                }

            }

            panel.add(button);
            frame.setVisible(true);

            buttonsIndex[i] = button;

            final int index = i;
            button.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    System.out.println("Button clicked med index: " + index);
                    result= logik.slidingMetod(index);
                    uppdateraGUI(result);
                }
            });
        }


        //Skapar knappar
        JPanel buttonPanel = new JPanel();
        JButton buttonNewgame = new JButton("New game!");
        buttonPanel.add(buttonNewgame);
        buttonNewgame.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                newGame();
            }
        });
        frame.add(buttonPanel, BorderLayout.SOUTH);

        JButton demoButton = new JButton("Demo win");
        buttonPanel.add(demoButton);
        demoButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                demoWin();
            }
        });


    }

    private void uppdateraGUI(){
        uppdateraGUI(false);
    }

    private void uppdateraGUI(boolean result) {
        for (int i = 0; i < buttonsIndex.length; i++) {
            if (tileNumbers[i] == 0) {
                buttonsIndex[i].setBackground(Color.BLACK);
                buttonsIndex[i].setText("");
            } else {
                buttonsIndex[i].setText(String.valueOf(tileNumbers[i]));
                if (i % 2 == 0) {
                    buttonsIndex[i].setBackground(Color.YELLOW);
                } else {
                    buttonsIndex[i].setBackground(Color.ORANGE);
                }
            }
        }
        if (result) {
            JOptionPane.showMessageDialog(null, "Well done, you win!!");
        }

    }

    private void newGame() {
        Random rand = new Random();
        int randomNumber;
        int option =JOptionPane.showConfirmDialog(null,"Are you sure?", "New game", JOptionPane.YES_NO_OPTION);
        if (option == JOptionPane.YES_OPTION) {

            for (int i = 0; i < 15; i++) {
                boolean alreadyExists;
                do {
                    randomNumber = rand.nextInt(15) + 1;
                    alreadyExists = false;

                    for (int j = 0; j < i; j++) {
                        if (tileNumbers[j] == randomNumber) {
                            alreadyExists = true;
                            break;
                        }
                    }
                } while (alreadyExists);
                tileNumbers[i] = randomNumber;
            }
            tileNumbers[15] = 0;

            logik.resetEmptyIndex();
            uppdateraGUI();
        }else System.out.println("OK!");;

    }

    private void demoWin() {
        for (int i = 0; i < 15; i++) {
            tileNumbers[i] = i+1;
        }
        tileNumbers[15] = 0;
        logik.resetEmptyIndex();
        uppdateraGUI();
    }
}
