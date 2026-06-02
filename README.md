# Predictive Maintenance Failure Type Classification

A full-stack Machine Learning application that predicts the **type of machine failure** using industrial sensor data. The project leverages **IBM watsonx.ai AutoAI**, **Spring Boot**, and **React.js** to provide real-time predictive maintenance insights through an interactive dashboard.

---

## 🚀 Features

- Predict machine failure types in real-time
- IBM watsonx.ai deployed ML model integration
- Confidence score visualization
- Modern React dashboard UI
- Spring Boot REST API backend
- Failure type classification
- Industrial predictive maintenance workflow
- Responsive user interface

---

## 🏗️ System Architecture

```text
┌──────────────┐
│ React Client │
└──────┬───────┘
       │
       ▼
┌──────────────┐
│ Spring Boot  │
│ REST API     │
└──────┬───────┘
       │
       ▼
┌─────────────────────┐
│ IBM watsonx.ai      │
│ Online Deployment   │
└──────┬──────────────┘
       │
       ▼
┌─────────────────────┐
│ Failure Prediction  │
└─────────────────────┘
```

---

## 📊 Dataset

### Machine Predictive Maintenance Classification Dataset

The project uses a synthetic industrial predictive maintenance dataset designed to simulate real-world manufacturing environments.

### Dataset Size

```text
10,000 Records
```

### Original Dataset Features

| Feature | Description |
|----------|-------------|
| UDI | Unique Identifier |
| Product ID | Product Category + Serial Number |
| Type | Product Quality Type (L, M, H) |
| Air Temperature [K] | Ambient Temperature |
| Process Temperature [K] | Machine Process Temperature |
| Rotational Speed [rpm] | Machine Speed |
| Torque [Nm] | Applied Torque |
| Tool Wear [min] | Tool Wear Duration |
| Target | Failure / No Failure |
| Failure Type | Type of Failure |

---

## 🧹 Data Preprocessing

To prevent data leakage and improve model quality, the following columns were removed:

### Removed Features

```text
UDI
Product ID
Target
```

### Reason

#### UDI

- Unique identifier only
- No predictive value

#### Product ID

- Contains serial number information
- Product category already represented by Type

#### Target

- Causes data leakage when predicting Failure Type
- Provides information about whether a failure already occurred

---

## 🎯 Final Training Features

The model was trained using:

```text
Type
Air Temperature [K]
Process Temperature [K]
Rotational Speed [rpm]
Torque [Nm]
Tool Wear [min]
```

### Prediction Label

```text
Failure Type
```

---

## 🤖 Failure Classes

The model predicts one of the following classes:

```text
No Failure
Heat Dissipation Failure
Power Failure
Overstrain Failure
Tool Wear Failure
Random Failure
```

---

## 🧠 Machine Learning Workflow

### Step 1 - Data Collection

Industrial machine sensor data is collected from the predictive maintenance dataset.

### Step 2 - Data Cleaning

Remove:

```text
UDI
Product ID
Target
```

### Step 3 - Feature Selection

Selected Features:

```text
Type
Air Temperature
Process Temperature
Rotational Speed
Torque
Tool Wear
```

### Step 4 - AutoAI Training

IBM watsonx.ai AutoAI automatically:

- Performs feature engineering
- Trains multiple classification models
- Evaluates performance
- Selects the best pipeline

### Step 5 - Model Deployment

The best model is:

- Promoted to Deployment Space
- Deployed as Online Deployment
- Exposed through REST Scoring API

### Step 6 - Application Integration

```text
React Frontend
        ↓
Spring Boot API
        ↓
IBM Watson Scoring API
        ↓
Failure Type Prediction
        ↓
Dashboard Visualization
```

---

## 📂 Project Structure

```text
.
├── backend
│   ├── HELP.md
│   ├── mvnw
│   ├── mvnw.cmd
│   ├── pom.xml
│   └── src
│       ├── main
│       │   ├── java
│       │   │   └── com
│       │   │       └── ml
│       │   │           └── predictive_maintenance
│       │   │               ├── controller
│       │   │               │   └── PredictionController.java
│       │   │               ├── dto
│       │   │               │   └── PredictionRequest.java
│       │   │               ├── PredictiveMaintenanceApplication.java
│       │   │               └── service
│       │   │                   └── WatsonService.java
│       │   └── resources
│       │       ├── application.properties
|       |       ├── application-dev.properties            
│       │       ├── static
│       │       └── templates
│       └── test
│
├── frontend
│   ├── public
│   ├── src
│   │   ├── components
│   │   │   ├── PredictionForm.jsx
│   │   │   └── ResultCard.jsx
│   │   ├── services
│   │   │   └── api.js
│   │   ├── App.jsx
│   │   ├── App.css
│   │   └── main.jsx
│   └── package.json
│
├── screenshots
│
└── README.md
```

---

## 🖥️ Application Workflow
![Workflow](./screenshots/workflow.png)
### User Input

The user enters:

- Type
- Air Temperature
- Process Temperature
- Rotational Speed
- Torque
- Tool Wear

### Backend Processing

Spring Boot:

1. Receives request
2. Generates IBM IAM token
3. Calls Watson Deployment API

### Model Prediction

IBM watsonx.ai:

1. Scores the input
2. Predicts failure type
3. Returns confidence score

### Result Display

Frontend displays:

- Predicted Failure Type
- Confidence Score
- Visual Status Indicator

---
## 📸 Screenshots

### Homepage Dashboard

The main dashboard where users enter machine parameters and request predictions.

![Homepage](./screenshots/homepage.png)

---

### IBM watsonx.ai Project

AutoAI project used for model training and experimentation.

![Watsonx Project](./screenshots/project-page(watsonx).png)

---

### Deployment Space

Model promoted to deployment space before creating an online deployment.

![Deployment Space](./screenshots/deployment-space.png)

---

### Online Deployment

Successfully deployed model available through IBM Watson Scoring API.

![Online Deployment](./screenshots/deployed.png)

---

### API Reference

IBM deployment endpoint and scoring reference.

![API Reference](./screenshots/deployment-page(API-reference).png)

---

### Batch Input Example

Sample input used for model testing.

![Batch Input](./screenshots/batch-input.png)

---

### Batch Output Example

Prediction output generated by the deployed model.

![Batch Output](./screenshots/batch-output.png)

---

### No Failure Prediction

Example where the machine is predicted to operate normally.

![No Failure](./screenshots/predicted-no-failure.png)

---
predicted-heat-desipation-failure.png
### Heat Dissipation Failure Prediction

Example prediction showing heat dissipation failure.

![Heat Dissipation Failure](./screenshots/predicted-heat-desipation-failure.png)

---

### Overstrain Failure Prediction

Example prediction showing overstrain failure.

![Overstrain Failure](./screenshots/predicted-overstain-failure.png)

---

### Power Failure Prediction

Example prediction showing power failure.

![Power Failure](./screenshots/predicted-power-failure.png)

---
## ⚙️ Backend Setup

Navigate to backend:

```bash
cd backend
```

### Configure Environment

Create the following files inside:

```text
backend/src/main/resources/
```

### application.properties

```properties
spring.application.name=machine-predictive-maintenance-classification

spring.profiles.active=dev
```

### application-dev.properties

```properties
ibm.api.key=YOUR_IBM_API_KEY

ibm.scoring.url=YOUR_IBM_DEPLOYMENT_SCORING_URL
```

### Obtaining IBM Credentials

#### IBM API Key

1. Login to IBM Cloud.
2. Navigate to:
   ```text
   Manage → Access (IAM) → API Keys
   ```
3. Create or copy an existing API Key.

#### IBM Scoring URL

1. Open IBM watsonx.ai.
2. Navigate to:
   ```text
   Deployment Space
   → Deployments
   → Your Deployment
   → API Reference
   ```
3. Copy the Scoring Endpoint URL.

---

### Run Backend

```bash
mvn spring-boot:run
```

Backend runs on:

```text
http://localhost:8080
```

---

### Verify Backend

Test endpoint:

```text
POST http://localhost:8080/api/predict
```

Sample Request:

```json
{
  "type": "H",
  "airTemperature": 310.0,
  "processTemperature": 325.0,
  "rotationalSpeed": 900,
  "torque": 95.0,
  "toolWear": 250
}
```

---

## 🎨 Frontend Setup

Navigate to frontend:

```bash
cd frontend
```

Install dependencies:

```bash
npm install
```

Start development server:

```bash
npm run dev
```

Application runs on:

```text
http://localhost:5173
```

---

## 📈 Example Prediction

### Input

```text
Type = H
Air Temperature = 310 K
Process Temperature = 325 K
Rotational Speed = 900 rpm
Torque = 95 Nm
Tool Wear = 250 min
```

### Output

```text
Prediction : Power Failure
Confidence : 80%
```

---

## 🔮 Future Enhancements

- Prediction history
- User authentication
- PDF report generation
- Maintenance recommendations
- Cloud deployment
- Real-time IoT sensor integration
- Analytics dashboard
- Failure trend visualization

---

## 👨‍💻 Author

AMARAVADI SANJAY

Developed using:

- IBM watsonx.ai AutoAI
- Spring Boot
- React.js
- REST APIs
- Machine Learning

For educational and predictive maintenance research purposes.
