Jatre-Namma Pride – README.md
# 🎉 Jatre-Namma Pride
### Android App Development using GenAI – Digital Guide to the Village Fair

Jatre-Namma Pride is a smart Android application designed to digitally organize and enhance the experience of traditional village fairs (Jatre). The app provides real-time event schedules, lost & found support, interactive maps, safety information, and a GenAI-powered assistant for visitors.

---

## 📌 Project Overview

Village fairs in rural India attract thousands of visitors, but managing schedules, navigation, safety, and information sharing becomes difficult without digital support.

This project solves those challenges through a mobile application that acts as a **Digital Guide to the Village Fair**.

The application includes:
- Live event schedule
- Current ongoing event highlight
- Lost & Found system
- Interactive Jatre Map
- Safety Hub
- Cultural stories
- AI chatbot assistance
- Real-time Firebase synchronization

---

# 🛠 Tech Stack

| Technology | Usage |
|------------|------|
| Android Studio | App Development |
| Kotlin / Java | Programming Language |
| Firebase Realtime Database | Real-time data sync |
| Firebase Authentication | Login & OTP |
| Firebase Cloud Storage | Image upload |
| Google Maps SDK | Interactive Map |
| Room Database | Offline caching |
| WorkManager | Background synchronization |
| Gemini API / OpenAI API | GenAI Chatbot |
| MVVM Architecture | Clean architecture |

---

# 📱 Features

## ✅ Must-Have Features

### 🔴 Live Event Schedule
- Displays all Jatre events
- Shows:
  - Upcoming
  - Live
  - Completed events

### ⭐ Current Event Highlight
- Highlights the currently running event in real time

### 🧾 Lost & Found Board
- Users can:
  - Post lost items/persons
  - Upload photos
  - Add descriptions

### ✔ Mark as Resolved
- Resolved posts move to archive

### 🗺 Jatre Map
- Interactive Google Map with:
  - Stalls
  - Parking
  - First-Aid
  - Toilets

### 🚑 Safety Hub
- Emergency contacts
- First-Aid locations
- Parking guidance

### 🔄 Real-Time Sync
- Firebase updates data instantly without refreshing

### 🔐 Authentication
- Google Sign-In
- Phone OTP Login
- Guest Mode

---

# 🤖 GenAI Integration

The app integrates GenAI APIs such as:
- Gemini API
- OpenAI GPT

### AI Features
- Smart chatbot
- Visitor guidance
- Event-related Q&A

### Example Questions
- “Where is the cattle fair?”
- “What time does the drama begin?”
- “Where is the parking area?”

---

# 🧠 Functional Requirements

| ID | Requirement |
|----|-------------|
| FR-01 | User Authentication |
| FR-02 | Live Event Schedule |
| FR-03 | Current Event Highlight |
| FR-04 | Lost & Found Board |
| FR-05 | Mark as Resolved |
| FR-06 | Google Maps Integration |
| FR-07 | Safety Hub |
| FR-08 | Real-time Firebase Updates |
| FR-09 | Cultural Stories |
| FR-10 | GenAI Chatbot |
| FR-11 | Push Notifications |
| FR-12 | Search & Filter |
| FR-13 | Admin Panel |
| FR-14 | Multi-language Support |

---

# 📂 Project Structure

```bash
Jatre-Namma-Pride/
│
├── app/
├── java/com/example/jatre/
│   ├── activities/
│   ├── adapters/
│   ├── models/
│   ├── repository/
│   ├── viewmodel/
│   ├── firebase/
│   └── utils/
│
├── res/
│   ├── layout/
│   ├── drawable/
│   ├── values/
│   └── navigation/
│
├── assets/
├── Firebase/
└── README.md
🔄 User Flow
1️⃣ Launch App
Login using:
OTP
Google Sign-In
Guest Mode
2️⃣ View Live Schedule
Displays ongoing and upcoming events
3️⃣ Navigate Fair
Open Jatre Map
View stalls and directions
4️⃣ Safety Assistance
Access emergency services
5️⃣ Report Lost Item
Upload image + description
6️⃣ Resolve Report
Mark found items as resolved
7️⃣ Explore Culture
Read legends and traditions
8️⃣ Ask AI Assistant
Get instant AI-powered answers
🎯 Non-Functional Requirements
Requirement	Description
Performance	Loads within 3 seconds
Reliability	Real-time sync
Scalability	Supports large fairs
Security	Firebase security rules
Accessibility	Beginner-friendly UI
Offline Support	Cached schedules
Maintainability	MVVM architecture
🎨 UI Design

The UI follows:

Festive color themes
Traditional motifs
Material 3 design
Simple navigation
Large readable fonts
🌍 Impact Goals
✅ Community Resilience

Improves crowd management using technology.

✅ Cultural Continuity

Preserves village traditions digitally.

✅ Public Safety

Provides emergency support and guidance.

✅ Digital Inclusion

Introduces technology to rural communities.

✅ Tourism Promotion

Encourages cultural tourism.

🚀 Future Enhancements
Crowd Heatmap
WhatsApp Sharing
Stall Reviews
AI Smart Recommendations
Multi-language Voice Assistant
Dark/Festival Mode
📸 Screens Suggested
Home Dashboard
Live Schedule Screen
Lost & Found Screen
Google Maps Screen
Safety Hub
AI Chatbot
🧪 Testing
Functional Testing
Schedule updates
Authentication
Firebase sync
UI Testing
Responsive layouts
Navigation flow
Performance Testing
High traffic simulation
Load testing
📦 Installation
Clone Repository
git clone https://github.com/yourusername/Jatre-Namma-Pride.git
Open in Android Studio
Open Android Studio
Select Open Project
Sync Gradle
Configure Firebase
Add google-services.json
Enable:
Authentication
Realtime Database
Cloud Storage
Run App
Shift + F10
