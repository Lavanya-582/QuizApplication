package com.quizApplication;
import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.util.Random;

public class QuizGui extends JFrame {
    private JPanel contentPane;
    private final ButtonGroup buttonGroup = new ButtonGroup();
    private int i = 0;  
    private long currentWinnings = 0;
    private long safePoint = 0;
    private boolean used5050 = false;
    private boolean usedPhone = false;
    private boolean usedAudience = false;
    private String[] ques = {
        "1. Which of these is NOT a primitive data type in Java?",
        "2. What is the default value of an int variable?",
        "3. Which keyword is used to create an object in Java?",
        "4. What is the size of a 'float' variable in Java?",
        "5. Which package contains the Random class?",
        "6. Which method is the entry point for any Java program?",
        "7. Which of these is used to find the length of a String?",
        "8. What is the index of the first element in a Java array?",
        "9. Which keyword is used to inherit a class in Java?",
        "10. Which component is responsible for running Java bytecode?"
    };
    private String[][] options = {
        {"A. int", "B. boolean", "C. String", "D. char"},
        {"A. 1", "B. 0", "C. null", "D. -1"},
        {"A. class", "B. new", "C. object", "D. build"},
        {"A. 2 bytes", "B. 4 bytes", "C. 8 bytes", "D. 16 bytes"},
        {"A. java.util", "B. java.io", "C. java.lang", "D. java.net"},
        {"A. start()", "B. init()", "C. main()", "D. run()"},
        {"A. size()", "B. length", "C. count()", "D. length()"},
        {"A. 1", "B. -1", "C. 0", "D. Any number"},
        {"A. extends", "B. implements", "C. includes", "D. import"},
        {"A. JDK", "B. JRE", "C. JVM", "D. JIT"}
    };
    private char[] answers = {'C', 'B', 'B', 'B', 'A', 'C', 'D', 'C', 'A', 'C'};
    private long[] rew = {1000, 2000, 4000, 8000, 16000, 32000, 64000, 128000, 256000, 500000}; 
    JLabel lblQuestionText, lblMoney;
    JRadioButton rdA, rdB, rdC, rdD;
    JButton btn50, btnPhone, btnAudience;
    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                QuizGui frame = new QuizGui();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }
    public QuizGui() {
        setTitle(" Quiz Application");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 600, 500);
        contentPane = new JPanel();
        contentPane.setBackground(new Color(0, 0, 64));  
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);       
        lblMoney = new JLabel("Question 1 for Rs." + rew[0]);
        lblMoney.setForeground(Color.YELLOW);
        lblMoney.setFont(new Font("Arial", Font.BOLD, 16));
        lblMoney.setBounds(20, 10, 300, 25);
        contentPane.add(lblMoney);
        lblQuestionText = new JLabel(ques[0]);
        lblQuestionText.setForeground(Color.WHITE);
        lblQuestionText.setFont(new Font("Arial", Font.BOLD, 14));
        lblQuestionText.setBounds(20, 40, 550, 40);
        contentPane.add(lblQuestionText);        
        rdA = new JRadioButton(options[0][0]); rdA.setBounds(20, 100, 200, 30);
        rdB = new JRadioButton(options[0][1]); rdB.setBounds(260, 100, 200, 30);
        rdC = new JRadioButton(options[0][2]); rdC.setBounds(20, 150, 200, 30);
        rdD = new JRadioButton(options[0][3]); rdD.setBounds(260, 150, 200, 30);       
        buttonGroup.add(rdA); buttonGroup.add(rdB); buttonGroup.add(rdC); buttonGroup.add(rdD);
        contentPane.add(rdA); contentPane.add(rdB); contentPane.add(rdC); contentPane.add(rdD);         
        JButton btnLock = new JButton("LOCK ANSWER");
        btnLock.setBounds(60, 250, 150, 40);
        contentPane.add(btnLock);     
        JButton btnQuit = new JButton("QUIT");
        btnQuit.setBounds(230, 250, 100, 40);
        contentPane.add(btnQuit); 
        btn50 = new JButton("50-50");
        btn50.setBounds(350, 250, 100, 40);
        contentPane.add(btn50);
        btnPhone = new JButton("PHONE FRIEND");
        btnPhone.setBounds(60, 310, 150, 40);
        contentPane.add(btnPhone);
        btnAudience = new JButton("AUDIENCE POLL");
        btnAudience.setBounds(230, 310, 150, 40);
        contentPane.add(btnAudience);
        btnLock.addActionListener(e -> checkAnswer()); 
        btnQuit.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "You chose to quit. You take home: Rs." + currentWinnings);
            System.exit(0);
        });
        btn50.addActionListener(e -> use5050());
        btnPhone.addActionListener(e -> usePhoneAFriend());
        btnAudience.addActionListener(e -> useAudiencePoll());
    }
    void use5050() {
        if (used5050) {
            JOptionPane.showMessageDialog(this, "Lifeline already used!");
            return;
        }       
        JRadioButton[] btns = {rdA, rdB, rdC, rdD};
        int correctIdx = answers[i] - 'A';
        Random rand = new Random();
        int removedCount = 0; 
        while (removedCount < 2) {
            int k = rand.nextInt(4);
            if (k != correctIdx && btns[k].isVisible()) {
                btns[k].setVisible(false);
                removedCount++;
            }
        }
        used5050 = true;
        btn50.setEnabled(false);
    }
    void usePhoneAFriend() {
        if (usedPhone) {
            JOptionPane.showMessageDialog(this, "Lifeline already used!");
            return;
        }
        Random rand = new Random();
        char suggested;
        if (rand.nextInt(10) < 7) {
            suggested = answers[i];
        } else {
            suggested = (char)('A' + rand.nextInt(4));
        }
        JOptionPane.showMessageDialog(this, "Friend: 'I think the answer is " + suggested + "!'");
        usedPhone = true;
        btnPhone.setEnabled(false);
    }
    void useAudiencePoll() {
        if (usedAudience) {
            JOptionPane.showMessageDialog(this, "Lifeline already used!");
            return;
        }
        Random rand = new Random();
        int correctIdx = answers[i] - 'A';
        int[] votes = new int[4]; 
        votes[correctIdx] = 50 + rand.nextInt(31);
        int remaining = 100 - votes[correctIdx];

        for (int k = 0; k < 4; k++) {
            if (k == correctIdx) continue;
            if (remaining > 0) {
                int share = rand.nextInt(remaining + 1);
                votes[k] = share;
                remaining -= share;
            } else {
                votes[k] = 0;
            }
        } 
        if (remaining > 0) {
            for (int k = 0; k < 4; k++) {
                if (k != correctIdx) {
                    votes[k] += remaining;
                    break;
                }
            }
        } 
        JPanel panel = new JPanel(new GridLayout(4, 1, 10, 10));
        String[] labels = {"A", "B", "C", "D"};
        for (int k = 0; k < 4; k++) {
            JProgressBar bar = new JProgressBar(0, 100);
            bar.setValue(votes[k]);
            bar.setStringPainted(true);
            bar.setString(labels[k] + ": " + votes[k] + "%");
            panel.add(bar);
        } 
        JOptionPane.showMessageDialog(this, panel, "Audience Poll Results", JOptionPane.PLAIN_MESSAGE);
        usedAudience = true;
        btnAudience.setEnabled(false);
    } 
    void checkAnswer() {
        char selected = ' ';
        if (rdA.isSelected()) selected = 'A';
        else if (rdB.isSelected()) selected = 'B';
        else if (rdC.isSelected()) selected = 'C';
        else if (rdD.isSelected()) selected = 'D';

        if (selected == ' ') {
            JOptionPane.showMessageDialog(this, "Please select an answer!");
            return;
        } 
        if (selected == answers[i]) {
            currentWinnings = rew[i];
            if (i == 4) safePoint = 16000;
            if (i == 7) safePoint = 128000;
            JOptionPane.showMessageDialog(this, "Correct! You won Rs." + rew[i]);          
            i++;  
            if (i < ques.length) {
                updateUI();
            } else {
                JOptionPane.showMessageDialog(this, "Congratulations! Game Finished!");
                System.exit(0);
            }
        } else {
            JOptionPane.showMessageDialog(this, "Wrong! Correct: " + answers[i] + "\nYou take Rs." + safePoint);
            System.exit(0);
        }
    }
    void updateUI() {
        lblQuestionText.setText(ques[i]);
        lblMoney.setText("Question " + (i+1) + " for Rs." + rew[i]);
        
        JRadioButton[] btns = {rdA, rdB, rdC, rdD};
        for(int k=0; k<4; k++) {
            btns[k].setText(options[i][k]);
            btns[k].setVisible(true);  
        }
        buttonGroup.clearSelection();
    }
}
