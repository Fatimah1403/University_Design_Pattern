# University Course Management System - Design Patterns Implementation

## 📚 Project Overview

A comprehensive Java-based University Course Management System that demonstrates the practical implementation of multiple design patterns. This project showcases how various Gang of Four (GoF) design patterns can be applied to solve real-world problems in an academic management context.

## 🎯 Project Purpose

This system is designed to manage university courses, faculty, students, and academic programs while demonstrating the following:
- Clean architecture using design patterns
- Separation of concerns
- Extensible and maintainable code structure
- Real-world application of OOP principles
- Academic administrative workflow automation

## 🏗️ Implemented Design Patterns

### **Behavioral Patterns**

#### 1. **Observer Pattern** (`com.university.cs665.behavioural.observer`)
- **Purpose**: Notify multiple stakeholders when course-related events occur
- **Components**:
    - `CourseSubject` - Subject being observed (courses)
    - `ChairpersonObserver` - Notifies department chairs of course changes
    - `StudentObserver` - Notifies students of course updates
    - `DepartmentObserver` - Notifies departments of course modifications
    - `CourseObserver` - Base observer for course notifications
    - `ObservableCourse` - Course implementation with observer support

#### 2. **Strategy Pattern** (`com.university.cs665.behavioural.strategy`)
- **Purpose**: Calculate GPA using different calculation strategies
- **Components**:
    - `GPACalculationStrategy` - Strategy interface
    - `StandardGPAStrategy` - Standard 4.0 scale calculation
    - `WeightedGPAStrategy` - Weighted GPA calculation for honors courses
    - `MajorGPAStrategy` - GPA calculation for major courses only
    - `PassFailGPAStrategy` - Pass/Fail grading strategy
    - `GPACalculator` - Context class for GPA calculations

### **Creational Patterns**

#### 3. **Builder Pattern** (`com.university.cs665.creational.builder`)
- **Purpose**: Construct complex Course objects step-by-step
- **Components**:
    - `CourseBuilder` - Builder for creating course instances with multiple optional parameters

#### 4. **Factory Pattern** (`com.university.cs665.creational.factorypattern`)
- **Purpose**: Create different types of Person objects (Students, Faculty, etc.)
- **Components**:
    - `PersonFactory` - Factory for creating Person instances

### **Structural Patterns**

#### 5. **Composite Pattern** (`com.university.cs665.structural.composite`)
- **Purpose**: Represent academic program hierarchies
- **Components**:
    - `AcademicComponent` - Component interface
    - `CourseLeaf` - Individual course (leaf node)
    - `ConcentrationComposite` - Concentration containing multiple courses

#### 6. **Decorator Pattern** (`com.university.cs665.structural.decorator`)
- **Purpose**: Add features to courses dynamically
- **Components**:
    - `CourseComponent` - Base component interface
    - `BasicCourse` - Concrete course implementation
    - `CourseDecorator` - Base decorator
    - `HonorsDecorator` - Adds honors designation
    - `LabDecorator` - Adds lab component
    - `OnlineDecorator` - Adds online delivery option

### **Common Domain Classes** (`com.university.cs665.common`)

#### Core Entities:
- **Person Hierarchy**:
    - `Person` - Base class for all people in the system
    - `Student` - Student entity
    - `Chairperson` - Department chairperson

- **Faculty Types**:
    - `Faculty` - Base faculty class
    - `FullTimeFaculty` - Full-time faculty members
    - `PartTimeFaculty` - Part-time/adjunct faculty

- **Academic Programs**:
    - `Program` - Base program class
    - `DegreeProgram` - Degree-granting programs
    - `CertificateProgram` - Certificate programs
    - `Concentration` - Specialization within programs

- **Course Management**:
    - `Course` - Core course entity

## 🛠️ Technologies Used

- **Language**: Java 11+
- **IDE**: IntelliJ IDEA
- **Build Tool**: Maven/Gradle
- **Testing**: JUnit 5
- **Version Control**: Git

## 📋 Prerequisites

- Java JDK 11 or higher
- IntelliJ IDEA (recommended)
- Git
- Maven or Gradle (if using build tools)

## 🚀 Getting Started

### Clone the Repository

```bash
git clone https://github.com/Fatimah1403/University_Design_Pattern.git
cd university-Design-patterns
```

### Open in IntelliJ IDEA

1. Open IntelliJ IDEA
2. Select **File** → **Open**
3. Navigate to the project directory
4. Click **OK**

### Run Test Classes

Each pattern includes a test class to demonstrate its functionality:

```bash
# Observer Pattern Demo
Run: ObserverTest.java

# Strategy Pattern Demo
Run: SimpleStrategyTest.java

# Builder Pattern Demo
Run: TestBuilderPattern.java

# Factory Pattern Demo
Run: TestFactoryPattern.java

# Composite Pattern Demo
Run: TestComposite.java

# Decorator Pattern Demo
Run: DecoratorPatternTest.java
```

## 📁 Project Structure

```
university-course-management-patterns/
│
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── university/
│                   └── cs665/
│                       ├── behavioural/
│                       │   ├── observer/
│                       │   │   ├── ChairpersonObserver.java
│                       │   │   ├── CourseObserver.java
│                       │   │   ├── CourseSubject.java
│                       │   │   ├── DepartmentObserver.java
│                       │   │   ├── ObservableCourse.java
│                       │   │   ├── ObserverTest.java
│                       │   │   └── StudentObserver.java
│                       │   └── strategy/
│                       │       ├── GPACalculationStrategy.java
│                       │       ├── GPACalculator.java
│                       │       ├── MajorGPAStrategy.java
│                       │       ├── PassFailGPAStrategy.java
│                       │       ├── SimpleStrategyTest.java
│                       │       ├── StandardGPAStrategy.java
│                       │       └── WeightedGPAStrategy.java
│                       ├── common/
│                       │   ├── faculty/
│                       │   │   ├── Faculty.java
│                       │   │   ├── FullTimeFaculty.java
│                       │   │   └── PartTimeFaculty.java
│                       │   ├── program/
│                       │   │   ├── CertificateProgram.java
│                       │   │   ├── DegreeProgram.java
│                       │   │   ├── Program.java
│                       │   │   ├── Chairperson.java
│                       │   │   ├── Concentration.java
│                       │   │   ├── Course.java
│                       │   │   ├── Person.java
│                       │   │   └── Student.java
│                       ├── creational/
│                       │   ├── builder/
│                       │   │   ├── CourseBuilder.java
│                       │   │   └── TestBuilderPattern.java
│                       │   └── factorypattern/
│                       │       ├── PersonFactory.java
│                       │       └── TestFactoryPattern.java
│                       └── structural/
│                           ├── composite/
│                           │   ├── AcademicComponent.java
│                           │   ├── ConcentrationComposite.java
│                           │   ├── CourseLeaf.java
│                           │   └── TestComposite.java
│                           └── decorator/
│                               ├── BasicCourse.java
│                               ├── CourseComponent.java
│                               ├── CourseDecorator.java
│                               ├── DecoratorPatternTest.java
│                               ├── HonorsDecorator.java
│                               ├── LabDecorator.java
│                               └── OnlineDecorator.java
│
├── .gitignore
└── README.md
```

## 💡 Usage Examples

### Observer Pattern - Course Update Notifications

```java
// Create a course that can be observed
ObservableCourse cs665 = new ObservableCourse("CS665", "Design Patterns");

// Create observers
StudentObserver studentObserver = new StudentObserver("John Doe");
ChairpersonObserver chairObserver = new ChairpersonObserver("Dr. Smith");

// Register observers
cs665.addObserver(studentObserver);
cs665.addObserver(chairObserver);

// Make a change - all observers get notified
cs665.updateCourseInfo("Room changed to B-201");
```

### Strategy Pattern - GPA Calculation

```java
GPACalculator calculator = new GPACalculator();

// Use standard GPA calculation
calculator.setStrategy(new StandardGPAStrategy());
double standardGPA = calculator.calculateGPA(grades);

// Switch to weighted GPA calculation
calculator.setStrategy(new WeightedGPAStrategy());
double weightedGPA = calculator.calculateGPA(grades);
```

### Decorator Pattern - Course Enhancement

```java
// Create a basic course
CourseComponent course = new BasicCourse("CS101", "Intro to Programming");

// Add online delivery
course = new OnlineDecorator(course);

// Add lab component
course = new LabDecorator(course);

// Add honors designation
course = new HonorsDecorator(course);

System.out.println(course.getDescription());
// Output: CS101: Intro to Programming [Honors] [With Lab] [Online]
```

## 🎓 Learning Objectives

This project helps understand:

1. **Pattern Selection**: When and why to use specific design patterns
2. **Pattern Implementation**: How to implement patterns in Java
3. **Pattern Combination**: How different patterns work together
4. **Real-world Application**: Applying patterns to solve actual problems
5. **Code Maintainability**: Creating extensible and maintainable code

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/NewFeature`)
3. Commit your changes (`git commit -m 'Add NewFeature'`)
4. Push to the branch (`git push origin feature/NewFeature`)
5. Open a Pull Request

## 📝 License

This project is developed for educational purposes as part of CS665 - Software Design and Patterns course.

## 👤 Author

**Fatimah**
- GitHub: [@Fatimah1403](https://github.com/Fatimah1403)
- Course: CS665 - Software Design and Patterns

## 🙏 Acknowledgments

- Course instructors and teaching assistants
- Gang of Four for design patterns foundation
- University academic structure for domain inspiration

---

⭐ If you found this project helpful for learning design patterns, please consider giving it a star!

*Last Updated: August 2025*