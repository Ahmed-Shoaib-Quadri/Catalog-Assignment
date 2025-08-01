# Polynomial Solver in Java

This Java application reads polynomial root data from a JSON file, decodes base-encoded values, and reconstructs the original polynomial. It uses **Lagrange Interpolation** to compute either the constant term (P(0)) or the full polynomial of degree \(k - 1\), where `k` is specified in the input JSON.

## 🚀 Features
- ✅ Reads input from a structured JSON file
- ✅ Handles values encoded in **different bases**
- ✅ Uses **BigInteger** to safely compute with large numbers
- ✅ Computes the **secret** (i.e., constant term) using Lagrange Interpolation
- ✅ CLI-based test case selection

## Project Structure

/project-root
│
├── PolynomialSolver.java
├── README.md
├── testcase1.json
├── testcase2.json
└── lib/
    └── json-20240303.jar

## How to run the program

Clone the repository into your local machine.

Run the following command in the terminal:
<code>java -cp ".;lib/json-20240303.jar" PolynomialSolver</code>

Enter the filenames of the testcases provided such as "testcase1.json" and "testcase2.json" 
The output is displayed in the terminal.

