# Fraud Detection System (Simple Rule-Based)

This is a **basic Java project** that simulates a simple fraud detection system.  
It reads customer transaction data from a CSV file and applies a few rule-based checks to classify transactions as **Safe** or **Fraudulent**.

---

## 🚀 How It Works
- The program reads `transactions.csv`.
- Each transaction contains:
  - Name  
  - Age  
  - Income  
  - Credit History  
- Fraud rules:
  1. If **income < 30,000** and **credit history is Bad** → Fraudulent.  
  2. If **age < 25** and **credit history is Bad** → Fraudulent.