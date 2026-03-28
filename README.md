# 🧠 Alzheimer’s Disease Prediction System (Explainable AI)

## 📌 Overview
This project predicts the stage of Alzheimer’s Disease using clinical, biological, and lifestyle parameters.  
It uses an **Explainable AI approach**, providing not only predictions but also the reasons behind them.

---

## 🚀 Features
- Stage-wise prediction:
  - Normal
  - Mild Cognitive Impairment
  - Moderate Alzheimer’s
  - Severe Alzheimer’s
- Explainable AI (shows reasons for prediction)
- Includes:
  - MMSE Score
  - MRI (MTA Score)
  - Blood Test (p-tau217)
  - Memory Score (LSMT)
  - Genetics
  - Sleep Hours
  - Heart Rate
- Web-based UI (3 pages):
  - Input Form
  - Result Page
  - Precautions Page

---

## 🛠️ Tech Stack
- **Backend:** Java, Spring Boot
- **Frontend:** HTML, CSS
- **Database:** MySQL (optional/JDBC)
- **Build Tool:** Maven

---

## 🧠 AI Logic (Explainable Model)
This system uses a **weighted scoring model** to simulate clinical diagnosis:

| Parameter | Contribution |
|----------|-------------|
| MMSE | Cognitive decline |
| MRI | Brain atrophy |
| p-tau | Biological marker |
| LSMT | Memory performance |
| Genetics | Risk factor |
| Sleep | Lifestyle factor |
| Heart Rate | Physiological factor |

The system calculates:
- Disease Stage
- Probability Score
- Reasons for prediction

---

## 🌐 Application Flow
1. Enter patient details  
2. Click **Predict**  
3. View:
   - Disease Stage  
   - Probability  
   - Explanation  
4. Check precautions & remedies  

---

## ▶️ How to Run
1. Clone the repository:
   ```bash
   git clone https://github.com/YOUR-USERNAME/alzheimers-prediction-stagewise.git
