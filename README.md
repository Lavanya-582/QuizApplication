# QuizApplication
 
GUI-based desktop quiz game inspired by Kaun Banega Crorepati. Built with Java Swing to simulate a professional quiz environment with lifelines, prize levels, and safety nets.

## Tech Stack
Java, Swing, AWT, OOP, Event Handling, Multi-dimensional Arrays, Random

## Key Features
- **Professional GUI**: JFrame + JPanel with dark blue theme and high-contrast text
- **10 Java MCQs**: Questions on core Java concepts with 4 options each
- **3 Lifelines**: 50-50, Phone a Friend, Audience Poll - each usable once
- **Prize System**: Progressive winnings from ₹1,000 to ₹5,00,000
- **Safety Nets**: Guaranteed prize at Question 5 (₹10,000) and Question 8 (₹80,000)
- **Real-time Validation**: Instant feedback via JOptionPane dialogs
- **Event-Driven Logic**: Lambda expressions for button clicks, dynamic UI updates

## System Design
- **Data Layer**: Arrays for questions, options, answers, rewards
- **UI Layer**: JRadioButton for selection, JButton for actions, JLabel for display  
- **Logic Layer**: Methods for `checkAnswer()`, `updateUI()`, lifeline implementations

## Lifeline Logic
1. **50-50**: Hides two incorrect options using `setVisible(false)`
2. **Phone a Friend**: 70% probability of correct answer using `Random` class
3. **Audience Poll**: 80% probability of correct answer suggestion
4. **Control**: Boolean flags ensure one-time use only
