# EmotiLog App - Code Overview & Architecture

## 📋 Table of Contents
1. [App Overview](#app-overview)
2. [Files: Setup vs Custom Code](#files-setup-vs-custom-code)
3. [Core Java Classes Explained](#core-java-classes-explained)
4. [OOP Concepts & Design Patterns](#oop-concepts--design-patterns)
5. [Architecture Overview](#architecture-overview)

---

## App Overview

**EmotiLog** is an Android emotion tracking application that allows users to:
- Log emotions by tapping emotion buttons (9 emotions: Happy, Sad, Angry, Excited, Calm, Grateful, Stressed, Tired, Confident)
- View all logged emotions in a scrollable list
- View daily summary showing emotion counts
- Delete today's logs

**Architecture**: Uses Room Database (SQLite) for local data persistence, RecyclerView for lists, and follows Android Activity-based navigation.

---

## Files: Setup vs Custom Code

### ✅ **Files from Android Studio Setup** (Not written by me)
These are standard Android project files:

1. **Build Configuration Files:**
   - `build.gradle.kts` (project & app level) - Dependency management
   - `gradle.properties` - Gradle configuration
   - `settings.gradle.kts` - Project settings
   - `proguard-rules.pro` - Code obfuscation rules

2. **Resource Files (partially setup, partially custom):**
   - `AndroidManifest.xml` - App configuration (I added Activity declarations)
   - `res/values/` - Colors, strings, themes (mostly setup)
   - `res/mipmap-*/` - App icons (setup)
   - `res/xml/` - Backup rules (setup)

3. **Kotlin Theme Files (Setup - Jetpack Compose, but app doesn't use Compose):**
   - `ui/theme/Color.kt`
   - `ui/theme/Theme.kt`
   - `ui/theme/Type.kt`
   - *Note: These are from the default template but the app uses traditional Views, not Compose*

### ✨ **Files Written by Me** (Custom App Code)

#### **Java Source Files (9 files):**

1. **`MainActivity.java`** - Main screen with emotion buttons
2. **`LogActivity.java`** - Displays all emotion logs
3. **`SummaryActivity.java`** - Shows daily emotion summary
4. **`EmotionLog.java`** - Entity class (Room database)
5. **`EmotionSummary.java`** - Data class for summary statistics
6. **`AppDatabase.java`** - Room database singleton
7. **`EmotionLogDao.java`** - Data Access Object interface
8. **`EmotionLogAdapter.java`** - RecyclerView adapter for logs
9. **`EmotionSummaryAdapter.java`** - RecyclerView adapter for summaries

#### **Layout XML Files (I created these):**
- `activity_main.xml` - Main screen layout
- `activity_log.xml` - Log list screen layout
- `activity_summary.xml` - Summary screen layout
- `item_emotion_log.xml` - RecyclerView item for logs
- `item_emotion_summary.xml` - RecyclerView item for summaries
- `menu/bottom_navigation_menu.xml` - Bottom navigation menu

---

## Core Java Classes Explained

### 1. **EmotionLog.java** - Entity Class
```java
@Entity(tableName = "emotion_logs")
public class EmotionLog
```

**Purpose**: Represents a single emotion log entry in the database.

**OOP Concepts:**
- **Entity Class**: Annotated with `@Entity` for Room ORM
- **Encapsulation**: Private fields with public getters/setters
- **JavaBean Pattern**: Standard POJO with no-arg constructor

**Fields:**
- `id` (long) - Primary key, auto-generated
- `emotionName` (String) - Name of emotion (e.g., "Happy")
- `emoji` (String) - Emoji representation (e.g., "😊")
- `timestamp` (long) - Unix timestamp in milliseconds

**Annotations:**
- `@Entity` - Marks as Room database table
- `@PrimaryKey(autoGenerate = true)` - Auto-incrementing primary key

---

### 2. **EmotionSummary.java** - Data Transfer Object (DTO)
```java
public class EmotionSummary
```

**Purpose**: Holds aggregated emotion data for the summary screen (emotion name, emoji, count).

**OOP Concepts:**
- **Value Object**: Immutable data container
- **POJO**: Plain Old Java Object, no framework dependencies

**Fields:**
- `emotionName` (String)
- `emoji` (String)
- `count` (int) - Number of times this emotion was logged today

**Note**: This is NOT a Room entity, just a data class for displaying aggregated results.

---

### 3. **AppDatabase.java** - Database Singleton
```java
@Database(entities = {EmotionLog.class}, version = 1)
public abstract class AppDatabase extends RoomDatabase
```

**Purpose**: Manages the Room database instance using Singleton pattern.

**OOP Concepts:**
- **Singleton Pattern**: Ensures only one database instance exists
- **Abstract Class**: Extends RoomDatabase (Room framework requirement)
- **Factory Method**: `getDatabase()` creates/returns the instance

**Key Methods:**
- `getDatabase(Context)` - Returns singleton instance
- `emotionLogDao()` - Abstract method returning DAO (implemented by Room)

**Thread Safety:**
- Uses `synchronized` block for double-checked locking pattern
- Prevents multiple database instances in multi-threaded scenarios

**Database Configuration:**
- Database name: "emotilog_database"
- Version: 1
- `allowMainThreadQueries()` - For simplicity (not recommended in production)

---

### 4. **EmotionLogDao.java** - Data Access Object Interface
```java
@Dao
public interface EmotionLogDao
```

**Purpose**: Defines database operations (CRUD) for EmotionLog entities.

**OOP Concepts:**
- **Interface**: Defines contract for database operations
- **DAO Pattern**: Separates data access logic from business logic
- **Annotation-based**: Uses Room annotations for SQL generation

**Methods:**
1. `insert(EmotionLog)` - Insert new log entry
2. `getAllLogs()` - Get all logs, newest first
3. `getLogsForDayRange(long, long)` - Get logs for specific day (for summary)
4. `deleteLogsForDay(long, long)` - Delete logs for specific day

**SQL Queries:**
- Room automatically generates SQL from annotations
- `@Query` annotations contain SQL with parameters (`:paramName`)

---

### 5. **MainActivity.java** - Main Screen Activity
```java
public class MainActivity extends AppCompatActivity
```

**Purpose**: Main screen with 3x3 grid of emotion buttons and navigation.

**OOP Concepts:**
- **Inheritance**: Extends `AppCompatActivity`
- **Encapsulation**: Private fields and methods
- **Inner Class**: `EmotionData` helper class (static nested class)
- **Strategy Pattern**: Different click listeners for different buttons

**Key Components:**
- **Emotion Map**: `HashMap<Integer, EmotionData>` - Maps button IDs to emotion data
- **Database Reference**: `AppDatabase` and `EmotionLogDao` instances
- **Toast Management**: Single Toast instance to prevent stacking

**Key Methods:**
- `onCreate()` - Initializes UI and database
- `initializeEmotionMap()` - Populates emotion data map
- `setupEmotionButtons()` - Sets click listeners for all 9 buttons
- `logEmotion(String, String)` - Creates and saves emotion log
- `setupDeleteButton()` - Sets up delete with confirmation dialog
- `deleteTodayLogs()` - Deletes logs for current day (runs in background thread)
- `setupBottomNavigation()` - Handles navigation between screens

**Threading:**
- Database operations run in background threads (`new Thread()`)
- UI updates use `runOnUiThread()`

**Inner Class:**
```java
private static class EmotionData {
    String emoji;
    String name;
}
```
- Static nested class (doesn't need outer class instance)
- Simple data container for emotion info

---

### 6. **LogActivity.java** - Log List Screen
```java
public class LogActivity extends AppCompatActivity
```

**Purpose**: Displays all logged emotions in a scrollable RecyclerView list.

**OOP Concepts:**
- **Inheritance**: Extends `AppCompatActivity`
- **Composition**: Contains `RecyclerView` and `EmotionLogAdapter`
- **Lifecycle Management**: Overrides `onResume()` to refresh data

**Key Components:**
- `RecyclerView` - Displays list of logs
- `EmotionLogAdapter` - Adapter for RecyclerView
- `LinearLayoutManager` - Vertical list layout

**Key Methods:**
- `onCreate()` - Sets up RecyclerView and adapter
- `loadLogs()` - Fetches all logs from database (background thread)
- `setupBottomNavigation()` - Navigation handling
- `onResume()` - Reloads logs when returning to screen

**Data Flow:**
1. Activity loads logs from database (background thread)
2. Updates adapter with new data (UI thread)
3. Adapter notifies RecyclerView to refresh

---

### 7. **SummaryActivity.java** - Summary Screen
```java
public class SummaryActivity extends AppCompatActivity
```

**Purpose**: Shows daily emotion counts/frequencies.

**OOP Concepts:**
- **Inheritance**: Extends `AppCompatActivity`
- **Composition**: Contains `RecyclerView` and `EmotionSummaryAdapter`
- **Data Aggregation**: Groups logs by emotion name and counts them

**Key Methods:**
- `loadSummary()` - Fetches today's logs and aggregates them
- **Aggregation Logic**: Uses `HashMap<String, EmotionSummary>` to group by emotion name
- Converts map to list for RecyclerView

**Data Processing:**
1. Get logs for today (using day range query)
2. Group by emotion name using HashMap
3. Count occurrences for each emotion
4. Convert to list and display

---

### 8. **EmotionLogAdapter.java** - RecyclerView Adapter
```java
public class EmotionLogAdapter extends RecyclerView.Adapter<EmotionLogAdapter.ViewHolder>
```

**Purpose**: Binds EmotionLog data to RecyclerView items.

**OOP Concepts:**
- **Inheritance**: Extends `RecyclerView.Adapter`
- **Generic Type**: `Adapter<ViewHolder>`
- **Static Inner Class**: `ViewHolder` pattern
- **Template Method Pattern**: Overrides adapter lifecycle methods

**Key Methods:**
- `onCreateViewHolder()` - Creates ViewHolder instances
- `onBindViewHolder()` - Binds data to ViewHolder
- `getItemCount()` - Returns number of items
- `updateLogs()` - Updates data and notifies RecyclerView

**ViewHolder Pattern:**
```java
static class ViewHolder extends RecyclerView.ViewHolder {
    TextView tvEmoji;
    TextView tvEmotionName;
    TextView tvTimestamp;
}
```
- Holds references to views (prevents repeated findViewById calls)
- Static class (doesn't need adapter instance)
- Extends `RecyclerView.ViewHolder`

**Date Formatting:**
- Uses `SimpleDateFormat` to format timestamps
- Format: "yyyy-MM-dd HH:mm:ss"

---

### 9. **EmotionSummaryAdapter.java** - RecyclerView Adapter
```java
public class EmotionSummaryAdapter extends RecyclerView.Adapter<EmotionSummaryAdapter.ViewHolder>
```

**Purpose**: Binds EmotionSummary data to RecyclerView items.

**OOP Concepts:**
- Same as EmotionLogAdapter (inheritance, ViewHolder pattern)
- **Reusability**: Similar structure to EmotionLogAdapter

**Key Difference:**
- Displays count instead of timestamp
- Uses `EmotionSummary` instead of `EmotionLog`

---

## OOP Concepts & Design Patterns

### 1. **Inheritance**
- All Activities extend `AppCompatActivity`
- Adapters extend `RecyclerView.Adapter`
- `AppDatabase` extends `RoomDatabase`
- ViewHolders extend `RecyclerView.ViewHolder`

### 2. **Encapsulation**
- Private fields with public getters/setters
- Methods are private unless needed externally
- Inner classes are private/static

### 3. **Abstraction**
- `EmotionLogDao` is an interface (abstract contract)
- `AppDatabase` is abstract (Room generates implementation)
- Activities abstract UI logic from database operations

### 4. **Polymorphism**
- Different Activities implement same navigation pattern
- Adapters use same interface but different data types
- `View.OnClickListener` interface used polymorphically

### 5. **Design Patterns Used:**

#### **Singleton Pattern** (`AppDatabase`)
- Ensures single database instance
- Thread-safe with synchronized block
- Lazy initialization

#### **DAO Pattern** (`EmotionLogDao`)
- Separates data access from business logic
- Provides abstraction over database operations

#### **Adapter Pattern** (`EmotionLogAdapter`, `EmotionSummaryAdapter`)
- Adapts data models to RecyclerView
- Decouples data from view representation

#### **ViewHolder Pattern** (in Adapters)
- Caches view references
- Improves RecyclerView performance

#### **Factory Method Pattern** (`AppDatabase.getDatabase()`)
- Creates and returns database instance
- Hides instantiation complexity

#### **Strategy Pattern** (Button Click Listeners)
- Different behaviors for different buttons
- Same interface, different implementations

### 6. **Composition**
- Activities contain RecyclerViews, Adapters, DAOs
- Adapters contain ViewHolders
- Database contains DAO

### 7. **Separation of Concerns**
- **Entity Layer**: `EmotionLog` (data model)
- **Data Access Layer**: `AppDatabase`, `EmotionLogDao` (database)
- **Presentation Layer**: Activities, Adapters (UI)
- **Business Logic**: Activity methods (emotion logging, aggregation)

---

## Architecture Overview

### **Layered Architecture:**

```
┌─────────────────────────────────────┐
│     Presentation Layer              │
│  (Activities, Adapters, Views)      │
├─────────────────────────────────────┤
│     Business Logic Layer            │
│  (Emotion logging, aggregation)     │
├─────────────────────────────────────┤
│     Data Access Layer               │
│  (DAO, Database)                    │
├─────────────────────────────────────┤
│     Data Layer                      │
│  (Room Database / SQLite)           │
└─────────────────────────────────────┘
```

### **Data Flow:**

1. **Logging Emotion:**
   ```
   User clicks button → MainActivity.logEmotion() 
   → Creates EmotionLog object 
   → Background thread: emotionLogDao.insert()
   → Saved to database
   ```

2. **Viewing Logs:**
   ```
   LogActivity.onCreate() 
   → Background thread: emotionLogDao.getAllLogs()
   → Returns List<EmotionLog>
   → UI thread: adapter.updateLogs()
   → RecyclerView displays items
   ```

3. **Viewing Summary:**
   ```
   SummaryActivity.loadSummary()
   → Background thread: emotionLogDao.getLogsForDayRange()
   → Aggregates by emotion name (HashMap)
   → Converts to List<EmotionSummary>
   → UI thread: adapter.updateSummaries()
   → RecyclerView displays counts
   ```

### **Threading Model:**
- **Main Thread (UI Thread)**: All UI operations, view updates
- **Background Threads**: All database operations (insert, query, delete)
- **Thread Communication**: `runOnUiThread()` to update UI from background threads

### **Database Schema:**
```sql
Table: emotion_logs
- id (INTEGER PRIMARY KEY AUTOINCREMENT)
- emotionName (TEXT)
- emoji (TEXT)
- timestamp (INTEGER)
```

---

## Key Interview Points

### **Why Room Database?**
- Type-safe SQL queries
- Compile-time query validation
- Automatic SQL generation
- Built-in support for LiveData, RxJava, Coroutines

### **Why RecyclerView?**
- Efficient for large lists (view recycling)
- Better performance than ListView
- Flexible layout managers
- ViewHolder pattern for optimization

### **Why Singleton for Database?**
- Prevents multiple database instances
- Ensures data consistency
- Reduces memory usage
- Thread-safe access

### **Why Background Threads for Database?**
- Room doesn't allow main thread database operations by default
- Prevents UI freezing during database operations
- Better user experience

### **OOP Principles Applied:**
1. **Single Responsibility**: Each class has one clear purpose
2. **Open/Closed**: Extendable through inheritance (Activities, Adapters)
3. **Liskov Substitution**: Activities can be used interchangeably in navigation
4. **Interface Segregation**: DAO interface is focused and minimal
5. **Dependency Inversion**: Activities depend on DAO interface, not implementation

---

## Summary

**Total Custom Java Files**: 9
**Architecture**: Layered (Presentation → Business → Data Access → Data)
**Database**: Room (SQLite wrapper)
**UI**: Traditional Views (not Compose)
**Design Patterns**: Singleton, DAO, Adapter, ViewHolder, Factory Method, Strategy
**Threading**: Background threads for database, UI thread for views

This app demonstrates solid Android development practices with proper separation of concerns, OOP principles, and design patterns commonly used in production Android applications.


