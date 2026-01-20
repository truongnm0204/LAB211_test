# Quy Tắc Viết Code

## 1. Không Sử Dụng Biến Toàn Cục

- **KHÔNG** khai báo biến ở phạm vi toàn cục (global scope)
- Tất cả biến phải được khai báo trong phạm vi hàm hoặc class
- Nếu cần chia sẻ dữ liệu giữa các hàm, truyền qua tham số hoặc sử dụng thuộc tính của class

```java
// SAI - Biến toàn cục
public class Example {
    static int count = 0;  // KHÔNG!

    public static void main(String[] args) {
        count++;
    }
}

// ĐÚNG - Biến trong phạm vi hàm/class
public class Example {
    private int count = 0;  // Thuộc tính của class

    public void increment() {
        count++;
    }
}
```

---

## 2. Phải Comment Cho Loop, Regex, Condition

### 2.1. Comment cho Loop (Vòng lặp)
```java
// Duyệt qua danh sách sinh viên để tính điểm trung bình
for (Student s : studentList) {
    total += s.getScore();
}

// Lặp cho đến khi người dùng nhập 'N' để thoát
while (true) {
    // code xử lý
    if (choice.equals("N")) break;
}
```

### 2.2. Comment cho Regex (Biểu thức chính quy)
```java
// Kiểm tra email hợp lệ: bắt đầu bằng chữ/số, có @, kết thúc bằng domain
String emailRegex = "^[a-zA-Z0-9]+@[a-zA-Z]+\\.[a-zA-Z]+$";

// Kiểm tra số điện thoại Việt Nam: bắt đầu bằng 0, có 10 chữ số
String phoneRegex = "^0[0-9]{9}$";

// Kiểm tra mã sinh viên: 2 chữ cái đầu + 6 chữ số
String studentIdRegex = "^[A-Z]{2}[0-9]{6}$";
```

### 2.3. Comment cho Condition (Điều kiện)
```java
// Kiểm tra sinh viên đạt loại giỏi: điểm TB >= 8.0 và không có môn nào dưới 5.0
if (average >= 8.0 && minScore >= 5.0) {
    return "Giỏi";
}

// Kiểm tra quyền admin: phải là admin và tài khoản đang hoạt động
if (user.isAdmin() && user.isActive()) {
    allowAccess();
}
```

---

## 3. Đặt Tên Biến Phải Rõ Ràng

- Tên biến phải thể hiện được **ý nghĩa** và **mục đích** sử dụng
- Sử dụng **camelCase** cho tên biến
- Tránh viết tắt không rõ nghĩa

| SAI | ĐÚNG | Giải thích |
|-----|------|------------|
| `int n;` | `int studentCount;` | Số lượng sinh viên |
| `String s;` | `String studentName;` | Tên sinh viên |
| `double x;` | `double averageScore;` | Điểm trung bình |
| `List l;` | `List<Student> studentList;` | Danh sách sinh viên |
| `int i;` | `int index;` hoặc `int counter;` | Chỉ số hoặc bộ đếm |
| `boolean b;` | `boolean isValid;` | Trạng thái hợp lệ |

```java
// SAI - Tên biến không rõ ràng
int n = 10;
String s = "Nguyen Van A";
double x = 8.5;

// ĐÚNG - Tên biến rõ ràng
int maxStudentCount = 10;
String studentName = "Nguyen Van A";
double averageScore = 8.5;
```

---

## 4. Tên Hàm Theo Kiểu [DoSomething]

- Tên hàm phải bắt đầu bằng **động từ** thể hiện hành động
- Sử dụng **camelCase** cho tên hàm
- Tên hàm phải cho biết **hàm làm gì**

| Mẫu tên hàm | Ý nghĩa | Ví dụ |
|-------------|---------|-------|
| `get___()` | Lấy giá trị | `getName()`, `getScore()`, `getStudentById()` |
| `set___()` | Gán giá trị | `setName()`, `setScore()` |
| `is___()` | Kiểm tra boolean | `isValid()`, `isEmpty()`, `isAdmin()` |
| `has___()` | Kiểm tra có hay không | `hasPermission()`, `hasData()` |
| `calculate___()` | Tính toán | `calculateAverage()`, `calculateTotal()` |
| `find___()` | Tìm kiếm | `findById()`, `findByName()` |
| `create___()` | Tạo mới | `createStudent()`, `createReport()` |
| `update___()` | Cập nhật | `updateScore()`, `updateProfile()` |
| `delete___()` | Xóa | `deleteStudent()`, `deleteById()` |
| `display___()` | Hiển thị | `displayMenu()`, `displayResult()` |
| `validate___()` | Kiểm tra hợp lệ | `validateInput()`, `validateEmail()` |
| `convert___()` | Chuyển đổi | `convertToString()`, `convertToJson()` |
| `load___()` | Tải dữ liệu | `loadFromFile()`, `loadConfig()` |
| `save___()` | Lưu dữ liệu | `saveToFile()`, `saveChanges()` |

```java
// SAI - Tên hàm không rõ ràng
public void process() { }
public void handle() { }
public void doIt() { }

// ĐÚNG - Tên hàm thể hiện hành động
public void calculateAverageScore() { }
public void displayStudentList() { }
public void validateUserInput() { }
public Student findStudentById(int id) { }
public void saveDataToFile(String filename) { }
```

---

## 5. Tên Class Đại Diện Cho Các Hàm Bên Trong

- Tên class phải thể hiện được **nhóm chức năng** của các hàm bên trong
- Sử dụng **PascalCase** cho tên class
- Tên class thường là **danh từ** hoặc **cụm danh từ**

| Loại Class | Quy tắc đặt tên | Ví dụ |
|------------|-----------------|-------|
| Model/Entity | Tên đối tượng | `Student`, `Product`, `Order` |
| Controller | Tên + Controller | `StudentController`, `OrderController` |
| Service | Tên + Service | `StudentService`, `ReportService` |
| View | Tên + View | `StudentView`, `MenuView` |
| Utils/Helper | Tên + Utils/Helper | `ValidationUtils`, `StringHelper` |
| DAO/Repository | Tên + DAO/Repository | `StudentDAO`, `ProductRepository` |
| Exception | Tên + Exception | `InvalidInputException`, `NotFoundException` |

```java
// SAI - Tên class không đại diện cho chức năng
public class Helper { }
public class Manager { }
public class Processor { }

// ĐÚNG - Tên class đại diện cho nhóm chức năng
public class StudentService {
    public void addStudent() { }
    public void updateStudent() { }
    public void deleteStudent() { }
    public Student findStudentById() { }
}

public class ValidationUtils {
    public static boolean validateEmail() { }
    public static boolean validatePhone() { }
    public static boolean validateName() { }
}

public class FileHandler {
    public void readFromFile() { }
    public void writeToFile() { }
    public void appendToFile() { }
}
```

---

## 6. Quy Tắc Viết Khung Chương Trình và Comment

### 6.1. Khung Chương Trình Theo Đề Bài

- Khung chương trình phải gọi **từng bước 1** như đề bài yêu cầu
- Thứ tự gọi hàm trong `main()` phải **giống với các bước** trong đề bài
- **QUAN TRỌNG:** Khung chương trình sẽ lấy từ phần **Function details** trong đề bài

### 6.1.1. Cách Xác Định Khung Chương Trình Từ Đề Bài

**Ví dụ đề bài Linear Search:**

```
Function details:
1. Display a screen to prompt users to input a positive decimal number.
   o Users run the program, display a screen to ask users to enter a number of array and a search number.
   o Users input a positive decimal number. Then, perform Function 2.

2. Display the found index in array.
   o Generate random integer in number range for each array element.
   o Display the array
   o Display the index of search number in array.
```

**Từ Function details trên → Khung chương trình:**

```java
public static void main(String[] args) {
    //Step 1: Display a screen for user to input positive number
    int num = inputPositiveNumber("Enter positive number: ", "The array size can't be 0 or below");

    //Step 2: Generate random number in number range for each array elements
    int[] array = generateRandomNumberInRange(num);

    //Step 3: input search value
    int search = inputSearchValue();

    //Step 4: Display the array
    displayArray(array);

    //Step 5: Display index of search number
    displayIndexOfSearchNumber(LinearSearch(array, search), search);
}
```

### 6.1.2. Quy Trình Viết Khung Chương Trình

| Bước | Hành động |
|------|-----------|
| 1 | Đọc kỹ phần **Function details** trong đề bài |
| 2 | Liệt kê từng bước theo thứ tự trong Function details |
| 3 | **Nếu có chữ "AND" → Tách thành các step riêng** |
| 4 | Mỗi bước = 1 comment + 1 lời gọi hàm tương ứng |
| 5 | Comment ghi theo format: `//Step X: [mô tả từ đề bài]` |

**QUAN TRỌNG:** Nếu trong Function details có chữ **"AND"** thì phải **tách thành các step riêng biệt**.

### 6.1.3. Ví Dụ 2: Fibonacci

**Đề bài:**

```
Program Specifications:
    Design a program that displays 45 sequence Fibonacci.

Function details:
1. Use recursion method to find 45 sequence Fibonacci AND display to screen.
```

**Phân tích:** Function details có chữ **"AND"** → Tách thành 2 step:
- Step 1: Generate 45 sequence Fibonacci numbers by recursion method
- Step 2: Display sequence Fibonacci

**Từ Function details trên → Khung chương trình:**

```java
public static void main(String[] args) {
    int[] fibonacciArray = new int[45];

    // Step 1: Generate 45 sequence Fibonacci numbers by recursion method
    generateFibonacciRecursive(fibonacciArray, 0);

    // Step 2: Display sequence Fibonacci
    displayFibonacci(fibonacciArray);
}
```

**Lưu ý:** Mặc dù đề bài chỉ có 1 function detail, nhưng vì có chữ **"AND"** nên phải tách thành 2 step.

### 6.1.4. Ví Dụ 3: Student Management

```java
// Ví dụ đề bài có 4 bước:
// Bước 1: Nhập danh sách sinh viên
// Bước 2: Hiển thị danh sách
// Bước 3: Tính điểm trung bình
// Bước 4: Xuất kết quả

public static void main(String[] args) {
    // Step 1: Input student list
    inputStudentList();

    // Step 2: Display student list
    displayStudentList();

    // Step 3: Calculate average score
    calculateAverage();

    // Step 4: Export result
    exportResult();
}
```

### 6.2. Quy Tắc Comment

**QUAN TRỌNG:**
- Comment chỉ dùng cho **đúng duy nhất 1 dòng code** ngay bên dưới nó
- Comment phải **mô tả dòng code đó làm gì** một cách rõ ràng
- Nếu có block code nhiều dòng, thêm 1 dòng comment mô tả cả block lên trên

### 6.2.1. Ví Dụ Comment Đúng Chuẩn

```java
private static void displayIndexOfSearchNumber(int[] array, int SearchValue) {
    int flag = 0;

    // loop from first element to last element in array
    for (int i = 0; i < array.length; i++) {

        // compare value of i with search value
        if (array[i] == SearchValue) {

            // display index of search number at position i
            System.out.println("Found " + SearchValue + " at index: " + i);
            flag = 1;
        }
    }

    // check position of Search value in array
    if (flag == 0) {
        System.out.println("Not found " + SearchValue + " in array!");
    }
}
```

### 6.2.2. Quy Tắc Chi Tiết

| Loại code | Comment mẫu |
|-----------|-------------|
| Vòng lặp for | `// loop from first element to last element in array` |
| Điều kiện if | `// compare value of i with search value` |
| In ra màn hình | `// display index of search number at position i` |
| Kiểm tra flag | `// check position of Search value in array` |

### 6.2.3. Comment Cho Từng Dòng Code

```java
// ĐÚNG - Mỗi dòng code quan trọng có comment riêng

// calculate average score of student
double average = (math + physics + chemistry) / 3;

// check if student is excellent
if (average >= 8.0) {
    return "Giỏi";
}
```

```java
// SAI - Comment cho nhiều dòng code
// calculate and check
double average = (math + physics + chemistry) / 3;
if (average >= 8.0) {
    return "Giỏi";
}
```

### 6.2.4. Comment Cho Block Code

Nếu có nhiều dòng code liên quan, thêm 1 dòng comment mô tả cả block lên trên.

```java
// ĐÚNG - Comment mô tả cả block
// calculate total score and count excellent students
int total = 0;
int countExcellent = 0;
for (Student s : studentList) {
    total += s.getScore();
    if (s.getScore() >= 8) {
        countExcellent++;
    }
}
```

### 6.3. Tóm Tắt Quy Tắc

| Quy tắc | Mô tả |
|---------|-------|
| Khung chương trình | Gọi hàm theo **đúng thứ tự** các bước trong đề bài |
| Comment mô tả code | Comment để **giải thích dòng code đó làm gì** |
| Comment cho 1 dòng | Chỉ comment cho **1 dòng code** ngay dưới nó |
| Comment cho block | Nếu có block code, thêm 1 dòng comment mô tả **cả block** lên trên |
| Vị trí comment | Comment nằm **ngay trên** dòng code cần giải thích |

---

## 7. Quy Tắc Khi Test

**QUAN TRỌNG:** Phải test hết các trường hợp rồi mới mang lên cho thầy check. Nếu mang lên chưa có output hoặc chưa test đủ thì thầy sẽ cho là **chưa test**.

### 7.1. Thứ Tự Test Khi Nhập Chuỗi

Khi bài yêu cầu nhập chuỗi, test theo thứ tự sau:

| STT | Test Case | Mô tả | Ví dụ Input |
|-----|-----------|-------|-------------|
| 1 | Chuỗi rỗng | Nhập rỗng (chỉ nhấn Enter) | `` |
| 2 | Ký tự đặc biệt | Nhập ký tự không hợp lệ | `@#$%`, `!@#` |
| 3 | Số âm | Nhập số âm | `-5`, `-100` |
| 4 | Số thực | Nhập số thập phân | `3.14`, `2.5` |
| 5 | Số 0 | Nhập số không | `0` |
| 6 | Giá trị đúng | Nhập giá trị hợp lệ | `Nguyen Van A`, `10` |

### 7.2. Thứ Tự Test Khi Nhập Số

Khi bài yêu cầu nhập số, test theo thứ tự sau:

| STT | Test Case | Mô tả | Ví dụ Input |
|-----|-----------|-------|-------------|
| 1 | Chuỗi rỗng | Nhập rỗng (chỉ nhấn Enter) | `` |
| 2 | Ký tự chữ | Nhập chữ cái | `abc`, `test` |
| 3 | Ký tự đặc biệt | Nhập ký tự đặc biệt | `@#$`, `!@#` |
| 4 | Số âm | Nhập số âm (nếu không cho phép) | `-1`, `-10` |
| 5 | Số 0 | Nhập số không | `0` |
| 6 | Số ngoài phạm vi | Nhập số vượt min/max | `11` (nếu max=10) |
| 7 | Giá trị đúng | Nhập giá trị hợp lệ | `5`, `8.5` |

### 7.3. Ví Dụ Test Cụ Thể

```
Ví dụ: Nhập điểm (0-10)

Test 1: [Enter] → "Input cannot be empty!"
Test 2: abc    → "Please input a valid number!"
Test 3: @#$    → "Please input a valid number!"
Test 4: -5     → "Score must be between 0 and 10!"
Test 5: 0      → OK (nếu 0 là hợp lệ)
Test 6: 15     → "Score must be between 0 and 10!"
Test 7: 8.5    → OK ✓
```

### 7.4. Checklist Trước Khi Nộp Bài

- [ ] Đã test chuỗi rỗng
- [ ] Đã test ký tự đặc biệt/không hợp lệ
- [ ] Đã test số âm
- [ ] Đã test số thực (nếu cần)
- [ ] Đã test số 0
- [ ] Đã test giá trị ngoài phạm vi
- [ ] Đã test giá trị đúng/hợp lệ
- [ ] Chương trình có output đầy đủ
- [ ] Tất cả các chức năng đều hoạt động đúng

---

## Checklist Kiểm Tra Tổng Hợp

### Code Quality
- [ ] Không có biến toàn cục trong code
- [ ] Tất cả vòng lặp (for, while, do-while) đều có comment giải thích
- [ ] Tất cả regex đều có comment giải thích pattern
- [ ] Tất cả điều kiện phức tạp đều có comment giải thích
- [ ] Tên biến rõ ràng, có ý nghĩa
- [ ] Tên hàm bắt đầu bằng động từ, thể hiện được chức năng
- [ ] Tên class đại diện cho nhóm hàm bên trong

### Khung Chương Trình và Comment
- [ ] Khung chương trình gọi hàm theo đúng thứ tự các bước trong đề bài
- [ ] Comment mô tả **dòng code đó làm gì** một cách rõ ràng
- [ ] Mỗi comment chỉ dành cho 1 dòng code ngay dưới nó
- [ ] Block code nhiều dòng có 1 dòng comment mô tả cả block lên trên
- [ ] Comment nằm ngay trên dòng code cần giải thích

### Testing
- [ ] Đã test tất cả các trường hợp input không hợp lệ
- [ ] Đã test tất cả các trường hợp input hợp lệ
- [ ] Chương trình có output đầy đủ
- [ ] Sẵn sàng demo cho thầy
