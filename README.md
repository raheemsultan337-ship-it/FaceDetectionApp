# FaceDetection Attendance App

An Android application that automates student attendance using real-time face recognition. Students are registered by capturing their face via camera, and attendance is marked by scanning a photo — the app matches detected faces against stored embeddings using a MobileFaceNet deep learning model.

---

## Features

- **Register Students** — Capture one or more face photos per student alongside their name and registration number. Multiple samples improve recognition accuracy.
- **Mark Attendance** — Take a photo of a group or individual; all detected faces are matched against the database and marked present or absent automatically.
- **Attendance History** — Browse a full log of every attendance event with student name, registration number, and present/absent status.
- **On-device inference** — All face recognition runs locally using TensorFlow Lite. No internet connection or server required.

---

## Tech Stack

| Layer | Technology |
|---|---|
| Platform | Android (Java) |
| Min SDK | 21 (Android 5.0) |
| Target SDK | 35 |
| Face Detection | Google ML Kit Face Detection |
| Face Recognition | MobileFaceNet (TFLite, 192-dim embeddings) |
| Database | SQLite via `SQLiteOpenHelper` |
| Build | Gradle |

---

## Project Structure

```
FaceDectectionApp2/
├── app/
│   └── src/
│       └── main/
│           ├── java/com/example/facedectectionapp/
│           │   ├── MainActivity.java              # Home screen — navigation hub
│           │   ├── AddStudentActivity.java        # Register a new student with face capture
│           │   ├── MarkAttendanceActivity.java    # Scan photo, match faces, record attendance
│           │   ├── AttendanceHistoryActivity.java # View the full attendance log
│           │   ├── AttendanceHistoryAdapter.java  # RecyclerView adapter for history list
│           │   ├── AttendanceAdapter.java         # Adapter for attendance records
│           │   ├── FaceNetModel.java              # TFLite inference wrapper (MobileFaceNet)
│           │   ├── DatabaseHelper.java            # SQLite CRUD + cosine-distance face matching
│           │   ├── Student.java                   # Student data model
│           │   ├── AttendanceRecord.java          # Attendance record data model
│           │   └── AttendanceLog.java             # Attendance log model
│           ├── assets/
│           │   └── mobilefacenet.tflite           # Pre-trained MobileFaceNet model
│           ├── res/
│           │   ├── layout/                        # XML layouts for all screens
│           │   ├── values/                        # Colors, strings, themes
│           │   └── ...
│           └── AndroidManifest.xml
├── build.gradle
├── settings.gradle
└── README.md
```

---

## How It Works

### Face Registration
1. User enters student name and registration number.
2. Camera opens; a photo is taken.
3. ML Kit detects and crops the face bounding box.
4. MobileFaceNet converts the cropped face into a 192-dimensional L2-normalized embedding.
5. The embedding (and optionally more from repeated captures) is stored in SQLite alongside the student's details.

### Attendance Marking
1. User takes a photo (can include multiple people).
2. ML Kit detects all faces in accurate mode.
3. Each face is cropped, scaled to 112×112 px, and run through MobileFaceNet.
4. The resulting embedding is compared against every stored embedding using Euclidean distance.
5. If the nearest distance is below threshold (1.0), the student is marked **Present**; otherwise the face is marked **Absent / Unknown**.
6. Duplicate detections within one scan are de-duplicated.

---

## Getting Started

### Prerequisites

- Android Studio (Hedgehog or later recommended)
- Android device or emulator running API 21+
- Camera hardware (physical device recommended for accurate face capture)

### Build & Run

1. **Clone the repository**
   ```bash
   git clone https://github.com/raheemsultan337/FaceDetectionApp.git
   cd FaceDetectionApp
   ```

2. **Open in Android Studio**
   - File → Open → select the cloned folder.

3. **Sync Gradle**
   - Android Studio will prompt to sync; click **Sync Now**.

4. **Run on device**
   - Connect an Android device with USB debugging enabled, or launch an AVD.
   - Click **Run ▶** (or `Shift + F10`).

5. **Grant camera permission** when prompted on first launch.

---

## Usage

### Registering a Student
1. Tap **Add Student** on the home screen.
2. Enter the student's full name and registration number.
3. Tap **Capture Face** — the camera opens.
4. Take a clear, well-lit photo of the student's face.
5. Repeat capture for additional samples (optional but recommended).
6. Tap **Save Student**.

### Marking Attendance
1. Tap **Mark Attendance** on the home screen.
2. Tap **Start Scan** and take a photo of the student(s).
3. The app displays each detected face and whether they were recognized.

### Viewing History
1. Tap **View History** on the home screen.
2. Browse the full log of attendance events.

---

## Permissions

| Permission | Reason |
|---|---|
| `CAMERA` | Required to capture face photos for registration and attendance |

---

## Database Schema

**`students` table**

| Column | Type | Description |
|---|---|---|
| `id` | INTEGER PK | Auto-increment identifier |
| `name` | TEXT | Student full name |
| `reg_number` | TEXT | Registration number |
| `image_path` | TEXT | Path to saved face image |
| `embedding` | TEXT | Semicolon-separated face embeddings |

**`attendance_log` table**

| Column | Type | Description |
|---|---|---|
| `id` | INTEGER PK | Auto-increment log entry |
| `student_id` | INTEGER | Foreign key → students.id |
| `present` | INTEGER | 1 = present, 0 = absent |

---

## License

This project is open-source and available under the [MIT License](LICENSE).
