# Pass-Vault
# 🔐 PassVault - Password Manager (Java Swing Project)

## 📌 Overview

PassVault is a desktop-based password manager application developed using Java Swing. It allows users to securely store, manage, and retrieve passwords using a master key authentication system.

The application ensures that all stored passwords are encrypted and can only be accessed after successful login.

---

## ⚙️ Tech Stack

* **Language:** Java
* **UI Framework:** Java Swing, AWT
* **Concepts Used:**

  * OOP (Inheritance, Encapsulation)
  * Event Handling
  * Exception Handling
  * File Handling
  * Multithreading (basic usage if extended)
  * Encryption & Hashing

---

## 📂 Project Structure

* `Main/PasswordsVault.java` → Main application (Entry point)
* `UserInterface/` → UI Screens (Login, Register, Vault)
* `Service/` → Security logic (Encryption, Hashing)
* `FilesPackage/` → File handling operations
* `Model/` → Data models (VaultEntry)
* `Exception/` → Custom exceptions (WeakPasswordException)

---

## 🚀 Requirements

Before running the project, make sure you have:

* Java JDK **8 or above**
* Any Java IDE:

  * IntelliJ IDEA / Eclipse / NetBeans
* Basic knowledge of Java execution

---

## ▶️ How to Run the Project

### Step 1: Compile the Project

Open terminal in project folder and run:

```bash
javac Main/PasswordsVault.java
```

---

### Step 2: Run the Application

```bash
java Main.PasswordsVault
```

---

### Step 3: Using the Application

1. **First Time Use**

   * Register a Master Key (minimum 8 characters)

2. **Login**

   * Enter your Master Key

3. **Vault Features**

   * Add new password
   * Generate strong password
   * Save encrypted password
   * View stored passwords (after decryption)
   * Logout securely

---

## 🔐 Security Features

* Master Key is **hashed**
* Passwords are **encrypted before storage**
* Weak passwords are restricted using custom exception
* Data stored securely using file handling

---

## ❗ Important Notes

* Do not forget your Master Key (cannot be recovered)
* All passwords are linked to your master key
* Weak passwords will not be accepted

---

## 🧠 Concepts Covered (For Lab Exam)

* Swing GUI design
* Event handling (ActionListener)
* Exception handling (custom exception)
* File handling
* OOP design (multi-class interaction)
* Encryption & hashing

---

## 📌 Future Enhancements

* Add database (MySQL)
* Add GUI improvements (themes)
* Add multi-user support
* Add cloud backup

---

## 👨‍💻 Author

      *Developed as part of OOP Java Lab Project 
      
       * Abhinay Teja — Team Lead and Security and GUI Integration
       * Veerababu — Frontend Development
       * Govardhan — File Handling Module
       * Althaf — Model Design

---
