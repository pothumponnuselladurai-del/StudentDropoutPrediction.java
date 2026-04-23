📘 Student Dropout Prediction System

🔷 Project Overview

This project aims to predict whether a student is likely to drop out or continue their studies using basic Machine Learning concepts implemented in Java.

The system uses input features such as attendance, marks, study hours, and family income to calculate the probability of dropout.



🔷 Objectives

- Identify students at risk of dropping out
- Apply basic classification techniques
- Understand correlation between academic and social factors



🔷 Technologies Used

- Java (Core Java)
- VS Code (IDE)
- Machine Learning Concept (Logistic Regression - simplified)



🔷 Features

- Takes user input (Attendance, Marks, Study Hours, Income)
- Uses weighted formula for prediction
- Displays dropout probability
- Gives final prediction (Dropout / Continue)



🔷 Input Parameters

- Attendance (%)
- Marks (out of 100)
- Study Hours (per day)
- Family Income (in thousands)



🔷 How It Works

1. Accepts input values from user
2. Applies a weighted mathematical model
3. Uses sigmoid function to calculate probability
4. Compares probability with threshold (0.5)
5. Displays prediction result



🔷 Sample Output

Dropout Probability: 0.73
Prediction: Student is likely to DROPOUT



🔷 Correlation Analysis

- Attendance ↑ → Dropout ↓
- Marks ↑ → Dropout ↓
- Study Hours ↑ → Dropout ↓
- Income ↓ → Dropout ↑



🔷 How to Run

1. Install Java (JDK)
2. Open project in VS Code
3. Compile:
   javac StudentDropoutPrediction.java
4. Run:
   java StudentDropoutPrediction


🔷 Future Enhancements

- Use real dataset (CSV file)
- Implement actual machine learning training
- Add graphical user interface (GUI)
- Improve prediction accuracy



🔷 Conclusion

This project demonstrates how basic Machine Learning concepts can be applied in Java to solve real-world problems like student dropout prediction.

---

✨ Developed for academic learning purposes
