# CLAUDE.md — Java Learning System

## 🎯 Mục tiêu
Học Java từ cơ bản đến nâng cao theo lộ trình roadmap.sh/java,
kết hợp **Linux (WSL2)** và **Docker** để build môi trường thực chiến.

---

## ⚙️ Môi trường
- OS: Windows + WSL2 (Ubuntu)
- Runtime: OpenJDK (chạy trong Docker container)
- Build tool: Maven / Gradle (tùy topic)
- Editor: VS Code + WSL Remote Extension

---

## 📋 Lộ trình học (roadmap.sh/java)

Cấu trúc phân cấp: **Phase → Section → Topic**

### PHASE 1 — Fundamentals
```
[ ] 1.1  Syntax Basics
         [ ] 1.1.1  Variables & Data Types (int, long, double, boolean, char, String)
         [ ] 1.1.2  Type Casting & Type Conversion
         [ ] 1.1.3  Operators (arithmetic, relational, logical, bitwise, ternary)
         [ ] 1.1.4  String & StringBuilder
         [ ] 1.1.5  User Input (Scanner)

[ ] 1.2  Control Flow
         [ ] 1.2.1  if / else if / else
         [ ] 1.2.2  switch / switch expression (Java 14+)
         [ ] 1.2.3  for / while / do-while
         [ ] 1.2.4  break / continue / labels

[ ] 1.3  Functions & Methods
         [ ] 1.3.1  Method declaration & return types
         [ ] 1.3.2  Method overloading
         [ ] 1.3.3  Varargs
         [ ] 1.3.4  Recursion

[ ] 1.4  Arrays & Collections Basics
         [ ] 1.4.1  Arrays (1D, 2D)
         [ ] 1.4.2  ArrayList
         [ ] 1.4.3  LinkedList
         [ ] 1.4.4  HashMap / HashSet
         [ ] 1.4.5  Stack / Queue
```

### PHASE 2 — Object-Oriented Programming
```
[ ] 2.1  OOP Concepts
         [ ] 2.1.1  Class & Object
         [ ] 2.1.2  Constructor & this keyword
         [ ] 2.1.3  static keyword
         [ ] 2.1.4  Access Modifiers (public, private, protected, package-private)

[ ] 2.2  Inheritance & Polymorphism
         [ ] 2.2.1  extends & super keyword
         [ ] 2.2.2  Method Overriding & @Override
         [ ] 2.2.3  instanceof operator
         [ ] 2.2.4  Abstract class
         [ ] 2.2.5  Interface & default methods

[ ] 2.3  Advanced OOP
         [ ] 2.3.1  Encapsulation (getter/setter)
         [ ] 2.3.2  final keyword (variable, method, class)
         [ ] 2.3.3  Inner class / Anonymous class
         [ ] 2.3.4  Enum
         [ ] 2.3.5  Record (Java 16+)
```

### PHASE 3 — Java Core APIs
```
[ ] 3.1  Exception Handling
         [ ] 3.1.1  try / catch / finally
         [ ] 3.1.2  throws & throw
         [ ] 3.1.3  Checked vs Unchecked Exception
         [ ] 3.1.4  Custom Exception
         [ ] 3.1.5  try-with-resources

[ ] 3.2  Generics
         [ ] 3.2.1  Generic class & method
         [ ] 3.2.2  Bounded type parameters (extends, super)
         [ ] 3.2.3  Wildcard (?)

[ ] 3.3  Collections Framework
         [ ] 3.3.1  List, Set, Map interfaces
         [ ] 3.3.2  Comparable & Comparator
         [ ] 3.3.3  Iterator & for-each
         [ ] 3.3.4  Collections utility class

[ ] 3.4  File I/O
         [ ] 3.4.1  File, Path, Paths (java.nio)
         [ ] 3.4.2  FileReader / BufferedReader
         [ ] 3.4.3  FileWriter / BufferedWriter
         [ ] 3.4.4  Serialization / Deserialization

[ ] 3.5  Date & Time API (java.time)
         [ ] 3.5.1  LocalDate / LocalTime / LocalDateTime
         [ ] 3.5.2  ZonedDateTime
         [ ] 3.5.3  DateTimeFormatter
         [ ] 3.5.4  Duration & Period
```

### PHASE 4 — Functional & Modern Java
```
[ ] 4.1  Functional Programming
         [ ] 4.1.1  Lambda Expression
         [ ] 4.1.2  Functional Interface (Function, Predicate, Consumer, Supplier)
         [ ] 4.1.3  Method Reference (::)

[ ] 4.2  Stream API
         [ ] 4.2.1  stream() / parallelStream()
         [ ] 4.2.2  filter, map, flatMap, reduce
         [ ] 4.2.3  collect, Collectors
         [ ] 4.2.4  sorted, distinct, limit, skip
         [ ] 4.2.5  Optional<T>

[ ] 4.3  Modern Java Features
         [ ] 4.3.1  var (Java 10+)
         [ ] 4.3.2  Text Blocks (Java 15+)
         [ ] 4.3.3  Pattern Matching instanceof (Java 16+)
         [ ] 4.3.4  Sealed classes (Java 17+)
```

### PHASE 5 — Concurrency & Memory
```
[ ] 5.1  Multithreading Basics
         [ ] 5.1.1  Thread class & Runnable interface
         [ ] 5.1.2  Thread lifecycle
         [ ] 5.1.3  synchronized keyword
         [ ] 5.1.4  volatile keyword

[ ] 5.2  Concurrency API
         [ ] 5.2.1  ExecutorService & ThreadPool
         [ ] 5.2.2  Future & Callable
         [ ] 5.2.3  CompletableFuture
         [ ] 5.2.4  Lock, ReentrantLock
         [ ] 5.2.5  Atomic classes

[ ] 5.3  JVM & Memory
         [ ] 5.3.1  JVM Architecture (Heap, Stack, Metaspace)
         [ ] 5.3.2  Garbage Collection basics
         [ ] 5.3.3  Class loading
```

### PHASE 6 — Build Tools & Testing
```
[ ] 6.1  Build Tools
         [ ] 6.1.1  Maven (pom.xml, lifecycle, dependencies)
         [ ] 6.1.2  Gradle (build.gradle, tasks)

[ ] 6.2  Testing
         [ ] 6.2.1  JUnit 5 (annotations, assertions)
         [ ] 6.2.2  Mockito
         [ ] 6.2.3  Test-Driven Development (TDD) basics
```

### PHASE 7 — Advanced & Ecosystem
```
[ ] 7.1  Design Patterns
         [ ] 7.1.1  Creational: Singleton, Factory, Builder
         [ ] 7.1.2  Structural: Adapter, Decorator, Proxy
         [ ] 7.1.3  Behavioral: Observer, Strategy, Command

[ ] 7.2  Spring Framework
         [ ] 7.2.1  Spring Core (IoC, DI)
         [ ] 7.2.2  Spring Boot
         [ ] 7.2.3  Spring MVC / REST API
         [ ] 7.2.4  Spring Data JPA
         [ ] 7.2.5  Spring Security basics

[ ] 7.3  Database
         [ ] 7.3.1  JDBC
         [ ] 7.3.2  Hibernate / JPA
         [ ] 7.3.3  Transaction management
```

---

## 🐳 Docker + Linux Integration

Mỗi **Phase** có môi trường Docker tương ứng:

| Phase | Docker setup |
|-------|-------------|
| 1–3   | `openjdk:21-slim` chạy file `.java` trực tiếp |
| 4–5   | Maven container, mount source code qua volume |
| 6     | Multi-stage build, test runner trong CI |
| 7     | `docker-compose`: app + MySQL/PostgreSQL |

**Linux skills song song:**
- Phase 1: filesystem navigation, `vim`/`nano`, shell basics
- Phase 2–3: shell script, process management, `grep`/`awk`/`sed`
- Phase 4–5: `htop`, `ps`, network basics, file permissions
- Phase 6: `cron`, log management, `systemd`
- Phase 7: Docker networking, volumes, `nginx` reverse proxy

---

## 🤖 Hướng dẫn cho Claude Code

### Lệnh được nhận dạng

| Lệnh của user | Hành động |
|---------------|-----------|
| `Bắt đầu [tên topic]` | Giải thích topic, chỉ render và hướng dẫn tạo file ở chat chứ không tự động tạo và tự động viết trực tiếp trong file, viết dòng nào và tạo file nào ra thì phải giải thích rõ ràng dòng đó và file đó |
| `Tiếp theo [tên topic]` | Tiếp tục kiến thức về `[tên topic]` đang học, nếu hết kiến thức về `[tên topic]` đó rồi thì tự động cho user chọn `Hỏi về [tên topic]` hay là `Bắt đầu [tên topic]` mới. |
| `Hỏi về [tên topic]` | Tạo 5 câu hỏi kiểm tra topic đó |
| `Học xong [tên topic]` | Đánh dấu `[x]` topic đó trong `PROGRESS.md`, tổng hợp kiến thức quan trọng vào `notes/[topic-slug].md` |
| `Tóm tắt tiến độ` | Đọc `PROGRESS.md`, render bảng tiến độ theo Phase |

### Khi nhận lệnh `Học xong [topic]`:
1. Đọc `PROGRESS.md`
2. Tìm topic tương ứng, đổi `[ ]` → `[x]` với timestamp
3. Tạo hoặc append file `notes/[topic-slug].md` với nội dung:
   - Khái niệm cốt lõi (bullet points)
   - Code snippet quan trọng nhất
   - Gotcha / common mistake
   - Docker/Linux connection (nếu có)
4. In ra: topic đã xong + topic tiếp theo

---

## 📁 Cấu trúc thư mục project

```
java-learning/
├── CLAUDE.md           ← file này
├── PROGRESS.md         ← tracking tiến độ (auto-updated)
├── notes/              ← tổng hợp kiến thức sau mỗi bài
│   ├── 1.1.1-variables-data-types.md
│   └── ...
├── phase-1/
│   ├── Dockerfile
│   ├── src/
│   │   └── Main.java
│   └── docker-compose.yml
├── phase-2/
│   └── ...
└── phase-7/
    ├── Dockerfile
    ├── docker-compose.yml  ← app + DB
    └── src/
```

---

## 📌 Trạng thái hiện tại

Xem file `PROGRESS.md` để biết topic nào đã học xong.

## Lưu ý quan trọng nhất

Đi sâu và gốc dễ vấn đề, không đi qua hời hợt, bản chất về cái nào thì phải giải thích rõ ràng chi tiết từng cái một về nó và các kiến thức liên quan đến nó.
