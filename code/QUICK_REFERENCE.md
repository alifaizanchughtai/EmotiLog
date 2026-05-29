# EmotiLog - Quick Interview Reference

## 🎯 App Purpose
Emotion tracking app: Log emotions → View logs → View daily summary

---

## 📁 Files Breakdown

### **Setup Files (Android Studio Generated)**
- Build files (`build.gradle.kts`, etc.)
- Resource files (icons, themes)
- Kotlin theme files (unused - app uses Views, not Compose)

### **Custom Java Files (9 files - I wrote these)**

#### **Activities (3)**
1. **MainActivity** - Emotion button grid, logging, delete
2. **LogActivity** - Scrollable list of all logs
3. **SummaryActivity** - Daily emotion counts

#### **Data Layer (3)**
4. **EmotionLog** - Entity class (Room database table)
5. **EmotionSummary** - DTO for summary statistics
6. **AppDatabase** - Database singleton (Room)

#### **Data Access (1)**
7. **EmotionLogDao** - Interface for database operations

#### **UI Adapters (2)**
8. **EmotionLogAdapter** - RecyclerView adapter for logs
9. **EmotionSummaryAdapter** - RecyclerView adapter for summaries

---

## 🏗️ Architecture

**Layers:**
1. **Presentation**: Activities, Adapters, Views
2. **Business Logic**: Emotion logging, aggregation
3. **Data Access**: DAO interface
4. **Data**: Room Database (SQLite)

---

## 🔑 Key OOP Concepts

### **Inheritance**
- Activities → `AppCompatActivity`
- Adapters → `RecyclerView.Adapter`
- Database → `RoomDatabase`

### **Encapsulation**
- Private fields, public getters/setters
- Private helper methods

### **Abstraction**
- `EmotionLogDao` interface (abstract contract)
- `AppDatabase` abstract class

### **Polymorphism**
- Multiple Activities, same navigation pattern
- Different adapters, same interface

### **Composition**
- Activities contain RecyclerViews, Adapters, DAOs
- Adapters contain ViewHolders

---

## 🎨 Design Patterns

1. **Singleton** - `AppDatabase` (single instance)
2. **DAO** - `EmotionLogDao` (data access abstraction)
3. **Adapter** - RecyclerView adapters (data → view)
4. **ViewHolder** - Cached view references (performance)
5. **Factory Method** - `AppDatabase.getDatabase()`

---

## 💾 Database

**Table**: `emotion_logs`
- `id` (auto-increment primary key)
- `emotionName` (String)
- `emoji` (String)
- `timestamp` (long)

**Operations:**
- `insert()` - Add new log
- `getAllLogs()` - Get all (newest first)
- `getLogsForDayRange()` - Get today's logs
- `deleteLogsForDay()` - Delete today's logs

---

## 🔄 Data Flow

### **Logging:**
Button click → `logEmotion()` → Create `EmotionLog` → Background thread: `dao.insert()`

### **Viewing Logs:**
`loadLogs()` → Background: `dao.getAllLogs()` → UI: `adapter.updateLogs()`

### **Viewing Summary:**
`loadSummary()` → Background: `dao.getLogsForDayRange()` → Aggregate by emotion → UI: `adapter.updateSummaries()`

---

## 🧵 Threading

- **UI Thread**: All view operations, RecyclerView updates
- **Background Threads**: All database operations
- **Communication**: `runOnUiThread()` to update UI from background

---

## 📊 Key Classes Explained

### **MainActivity**
- 3x3 emotion button grid
- Maps button IDs to emotion data (HashMap)
- Logs emotions with timestamp
- Delete today's logs (with confirmation)
- Bottom navigation

### **LogActivity**
- RecyclerView with all logs
- Loads on create and resume
- Bottom navigation

### **SummaryActivity**
- Aggregates today's logs by emotion name
- Uses HashMap to count occurrences
- Displays emotion + count

### **AppDatabase**
- Singleton pattern
- Thread-safe (synchronized)
- Returns DAO instance

### **EmotionLogDao**
- Interface with Room annotations
- 4 methods: insert, getAll, getDayRange, deleteDayRange
- Room generates SQL automatically

### **Adapters**
- Extend `RecyclerView.Adapter`
- Use ViewHolder pattern (static inner class)
- `onCreateViewHolder()` - Create views
- `onBindViewHolder()` - Bind data
- `updateLogs/Summaries()` - Refresh data

---

## 🎯 Interview Talking Points

1. **Why Room?** Type-safe, compile-time validation, automatic SQL
2. **Why RecyclerView?** Efficient, view recycling, ViewHolder pattern
3. **Why Singleton DB?** Single instance, thread-safe, consistency
4. **Why Background Threads?** Prevents UI freezing, Room requirement
5. **OOP Principles:** SRP, Encapsulation, Abstraction, Polymorphism
6. **Design Patterns:** Singleton, DAO, Adapter, ViewHolder

---

## 🔍 Code Highlights

- **Inner Class**: `EmotionData` in MainActivity (static nested)
- **Thread Safety**: Synchronized block in `AppDatabase.getDatabase()`
- **Data Aggregation**: HashMap grouping in `SummaryActivity`
- **Toast Management**: Single Toast instance to prevent stacking
- **Lifecycle**: `onResume()` to refresh data when returning

---

## 📝 Quick Facts

- **9 emotions**: Happy, Sad, Angry, Excited, Calm, Grateful, Stressed, Tired, Confident
- **3 screens**: Main (logging), Logs (list), Summary (counts)
- **Database**: Room (SQLite wrapper)
- **UI**: Traditional Views (not Compose)
- **Navigation**: Bottom navigation bar


