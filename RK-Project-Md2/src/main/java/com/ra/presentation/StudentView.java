package com.ra.presentation;

import com.ra.model.entity.Course;
import com.ra.model.entity.Student;
import com.ra.service.StudentService;
import com.ra.service.impl.StudentServiceImpl;

import javax.naming.NameClassPair;
import java.util.List;
import java.util.Scanner;

public class StudentView {
    private final StudentService studentService = new StudentServiceImpl();

    public void loginMenu(Scanner scanner) {
        while (true) {
            System.out.println("\n================ ĐĂNG NHẬP HỌC VIÊN ================");
            System.out.print("➜ Nhập Email hoặc Số điện thoại: ");
            String identifier = scanner.nextLine().trim();
            System.out.print("➜ Nhập mật khẩu: ");
            String password = scanner.nextLine().trim();

            Student loggedInStudent = studentService.loginStudent(identifier, password);

            if (loggedInStudent != null) {
                System.out.println("\n Đăng nhập thành công! Chào mừng học viên: " + loggedInStudent.getName());
                studentMenu(scanner, loggedInStudent);
                break;
            } else {
                System.out.println(" Thông báo: Đăng nhập thất bại. Vui lòng thử lại!");
                System.out.print("Bạn có muốn tiếp tục đăng nhập? (Y/N): ");
                String confirm = scanner.nextLine().trim();
                if (!confirm.equalsIgnoreCase("Y")) {
                    break;
                }
            }
        }
    }

    private void studentMenu(Scanner scanner, Student currentStudent) {
        while (true) {
            System.out.println("\n================ MENU CHỨC NĂNG HỌC VIÊN ================");
            System.out.println("1. Xem danh sách khóa học đã đăng ký");
            System.out.println("2. Tìm kiếm khóa học đã đăng ký theo tên");
            System.out.println("3. Sắp xếp khóa học đã đăng ký (Tên/ID)");
            System.out.println("4. Đăng ký khóa học mới");
            System.out.println("5. Hủy đăng ký khóa học (Trạng thái PENDING)");
            System.out.println("6. Thay đổi mật khẩu tài khoản");
            System.out.println("0. Đăng xuất (Quay lại menu chính)");
            System.out.print(" Mời bạn chọn chức năng (0-6): ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    viewEnrolledCourses(currentStudent.getId());
                    break;
                case "2":
                    searchEnrolledCourse(scanner, currentStudent.getId());
                    break;
                case "3":
                    sortEnrolledCoursesMenu(scanner, currentStudent.getId());
                    break;
                case "4":
                    registerNewCourse(scanner, currentStudent.getId());
                    break;
                case "5":
                    cancelCourseEnrollment(scanner, currentStudent.getId());
                    break;
                case "6":
                    changePasswordView(scanner, currentStudent.getId());
                    break;
                case "0":
                    System.out.println(" Đã đăng xuất tài khoản học viên an toàn.");
                    return; // Thoát hẳn hàm, quay lại màn hình trước đó
                default:
                    System.out.println(" Lựa chọn không hợp lệ! Vui lòng chỉ nhập từ số 0 đến 6.");
                    break;
            }
        }
    }

    private void viewEnrolledCourses(int studentId) {
        List<Course> courses = studentService.getEnrolledCourses(studentId);
        if (courses.isEmpty()) {
            System.out.println("ℹBạn chưa tham gia hoặc chưa đăng ký khóa học nào.");
        } else {
            System.out.println("\n DANH SÁCH KHÓA HỌC CỦA BẠN:");
            courses.forEach(course -> System.out.println(course.toString()));
        }
    }

    private void searchEnrolledCourse(Scanner scanner, int studentId) {
        System.out.print("➜ Nhập từ khóa tên khóa học muốn tìm kiếm: ");
        String keyword = scanner.nextLine().trim();
        List<Course> results = studentService.searchEnrolledCourseByName(studentId, keyword);

        if (results.isEmpty()) {
            System.out.println(" Không tìm thấy khóa học nào phù hợp với từ khóa: \"" + keyword + "\"");
        } else {
            System.out.println("\n KẾT QUẢ TÌM KIẾM ĐƯỢC LỌC BẰNG STREAM API:");
            results.forEach(course -> System.out.println(course.toString()));
        }
    }

    private void sortEnrolledCoursesMenu(Scanner scanner, int studentId) {
        System.out.println("\n--- SẮP XẾP KHÓA HỌC ---");
        System.out.print("Chọn tiêu chí (1 - Theo Tên, 2 - Theo ID): ");
        String criteriaInput = scanner.nextLine().trim();
        String sortBy = criteriaInput.equals("1") ? "name" : "id";

        System.out.print("Chọn thứ tự (1 - Tăng dần, 2 - Giảm dần): ");
        String orderInput = scanner.nextLine().trim();
        boolean ascending = orderInput.equals("1");

        List<Course> sortedCourses = studentService.sortEnrolledCourses(studentId, sortBy, ascending);
        System.out.println("\n DANH SÁCH KHÓA HỌC SAU KHI SẮP XẾP:");
        sortedCourses.forEach(course -> System.out.println(course.toString()));
    }

    private void registerNewCourse(Scanner scanner, int studentId) {
        System.out.println("\n--- ĐĂNG KÝ KHÓA HỌC MỚI ---");
        int courseId = -1;
        while (true) {
            System.out.print("➜ Nhập Mã ID khóa học muốn đăng ký: ");
            try {
                courseId = Integer.parseInt(scanner.nextLine().trim());
                break;
            } catch (NumberFormatException e) {
                System.out.println("⚠️ Lỗi: Mã khóa học bắt buộc phải là một số nguyên! Vui lòng nhập lại.");
            }
        }

        boolean success = studentService.registerCourse(studentId, courseId);
        if (success) {
            System.out.println(" Gửi yêu cầu đăng ký thành công! Vui lòng chờ Admin phê duyệt (PENDING).");
        }
    }

    private void cancelCourseEnrollment(Scanner scanner, int studentId) {
        System.out.println("\n--- HỦY ĐĂNG KÝ KHÓA HỌC ---");
        int courseId = -1;
        while (true) {
            System.out.print("➜ Nhập Mã ID khóa học muốn hủy: ");
            try {
                courseId = Integer.parseInt(scanner.nextLine().trim());
                break;
            } catch (NumberFormatException e) {
                System.out.println("⚠️ Lỗi: Mã khóa học phải là chữ số nguyên!");
            }
        }

        boolean success = studentService.cancelEnrollment(studentId, courseId);
        if (success) {
            System.out.println(" Đã hủy đăng ký khóa học thành công khỏi hệ thống.");
        }
    }
    private void changePasswordView(Scanner scanner, int studentId) {
        System.out.println("\n--- THAY ĐỔI MẬT KHẨU TÀI KHOẢN ---");
        System.out.print("➜ Nhập mật khẩu hiện tại (Mật khẩu cũ): ");
        String oldPassword = scanner.nextLine().trim();
        System.out.print("➜ Nhập mật khẩu mới: ");
        String newPassword = scanner.nextLine().trim();

        boolean success = studentService.updatePassword(studentId, oldPassword, newPassword);
        if (success) {
            System.out.println(" Chúc mừng: Thay đổi mật khẩu tài khoản thành công!");
        }
    }
    public void showAll() {
        List<Student> students = StudentService.getStudents();
        students.forEach(System.out::println);
    }
    public void createNewStudent(Scanner scanner) {
        System.out.println("\n========= THÊM MỚI HỌC VIÊN WPRO =========");
        Student student = new Student();

        while (true) {
            System.out.print("Nhập họ và tên học viên: ");
            String name = scanner.nextLine().trim();
            if (name.isEmpty()) {
                System.out.println("⚠️ Lỗi: Họ tên không được để trống!");
            } else if (!name.matches("^[a-zA-ZÀÁÂÃÈÉÊÌÍÒÓÔÕÙÚĂĐĨŨƠàáâãèéêìíòóôõùúăđĩũơƯĂÂÊÔƠưăâêôơ\\s]+$")) {
                System.out.println("⚠️ Lỗi: Họ tên chỉ được chứa ký tự chữ và khoảng trắng!");
            } else {
                student.setName(name);
                break;
            }
        }

        java.time.format.DateTimeFormatter formatter = java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy");
        while (true) {
            System.out.print("Nhập ngày sinh (dd/MM/yyyy, ví dụ: 28/06/2006): ");
            String dobInput = scanner.nextLine().trim();
            try {
                java.time.LocalDate parsedDob = java.time.LocalDate.parse(dobInput, formatter);
                if (parsedDob.isAfter(java.time.LocalDate.now())) {
                    System.out.println("⚠️ Lỗi: Ngày sinh không thể vượt quá ngày hiện tại!");
                } else {
                    student.setDob(parsedDob);
                    break;
                }
            } catch (java.time.format.DateTimeParseException e) {
                System.out.println("⚠️ Lỗi: Định dạng ngày sinh không hợp lệ! Vui lòng nhập đúng dd/MM/yyyy.");
            }
        }

        String emailRegex = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$";
        while (true) {
            System.out.print("Nhập địa chỉ Email: ");
            String email = scanner.nextLine().trim();
            if (email.isEmpty()) {
                System.out.println("⚠️ Lỗi: Email không được để trống!");
            } else if (!email.matches(emailRegex)) {
                System.out.println("⚠️ Lỗi: Định dạng Email không hợp lệ (Ví dụ: cuong@gmail.com)!");
            } else {
                student.setEmail(email);
                break;
            }
        }

        while (true) {
            System.out.print("Nhập giới tính (1 - Nam / 0 - Nữ): ");
            String sexInput = scanner.nextLine().trim();
            if (sexInput.equals("1")) {
                student.setSex(true);
                break;
            } else if (sexInput.equals("0")) {
                student.setSex(false);
                break;
            } else {
                System.out.println(" Lỗi: Chỉ chấp nhận nhập số 1 hoặc số 0!");
            }
        }

        while (true) {
            System.out.print("Nhập số điện thoại (Ấn Enter để bỏ qua): ");
            String phone = scanner.nextLine().trim();
            if (phone.isEmpty()) {
                student.setPhone(null); // Cho phép lưu giá trị null trong Database
                break;
            } else if (!phone.matches("^0[0-9]{9}$")) {
                System.out.println(" Lỗi: Số điện thoại phải gồm đúng 10 chữ số và bắt đầu bằng số 0!");
            } else {
                student.setPhone(phone);
                break;
            }
        }

        student.setRole("STUDENT");

        while (true) {
            System.out.print("Nhập mật khẩu tài khoản (Tối thiểu 6 ký tự): ");
            String password = scanner.nextLine().trim();
            if (password.contains(" ")) {
                System.out.println(" Lỗi: Mật khẩu không được chứa ký tự khoảng trắng!");
            } else if (password.length() < 6) {
                System.out.println(" Lỗi: Mật khẩu quá ngắn! Phải chứa ít nhất 6 ký tự trở lên.");
            } else {
                student.setPassword(password);
                break;
            }
        }

        student.setCreatedAt(java.time.LocalDate.now());

        com.ra.dao.StudentDAO studentDAO = new com.ra.dao.ipml.StudentDAOipml();
        boolean result = studentDAO.insert(student);

        if (result) {
            System.out.println(" Chúc mừng: Đã tạo mới và lưu học viên vào hệ thống thành công!");
        } else {
            System.out.println(" Thất bại: Đã xảy ra lỗi khi lưu học viên. Vui lòng kiểm tra lại kết nối Database.");
        }
    }
}