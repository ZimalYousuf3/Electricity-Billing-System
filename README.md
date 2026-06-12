# ⚡ Electricity Billing System

A Java Swing GUI application for calculating electricity bills based on consumer type — **Residential**, **Commercial**, and **Industrial**. Built using OOP inheritance and abstract classes.

---

## 📌 Features

- Select consumer type from a dropdown (Residential, Commercial, Industrial)
- Enter consumer name and units consumed
- Automatically calculates total bill based on selected consumer type
- Displays a clean billing summary in the app

---

## 🗂️ Project Structure

```
ElectricityBillingSystem/
├── Consumer.java       # Abstract base class
├── Residential.java    # Residential consumer (Rs. 15/unit)
├── Commercial.java     # Commercial consumer (Rs. 25/unit)
├── Industrial.java     # Industrial consumer (Rs. 40/unit)
└── GUI.java            # Java Swing GUI (main entry point)
```

---

## 💡 Consumer Rates

| Consumer Type | Rate per Unit |
|---------------|--------------|
| Residential   | Rs. 15       |
| Commercial    | Rs. 25       |
| Industrial    | Rs. 40       |

---

## 🛠️ Technologies Used

- Java (JDK 8+)
- Java Swing (GUI)
- Object-Oriented Programming (Inheritance, Abstraction)

---

## ▶️ How to Run

1. Clone the repository:
   ```bash
   git clone https://github.com/ZimalYousuf3/Electricity-Billing-System.git
   ```

2. Open the project in any Java IDE (Eclipse, IntelliJ, NetBeans).

3. Compile all `.java` files.

4. Run `GUI.java` as the main class.

---

## 📐 Class Diagram (Overview)

```
Consumer  (Abstract)
    ├── Residential
    ├── Commercial
    └── Industrial
GUI  (JFrame — uses all above classes)
```

---

## 👩‍💻 Author

**Zimal Yousuf**
BSCS Student | Fazaia Bilquis College of Education for Women
GitHub: [@ZimalYousuf3](https://github.com/ZimalYousuf3)

---

## 📄 License

This project is open source and available under the [MIT License](LICENSE).
