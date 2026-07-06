package com.ra;

import com.ra.model.entity.Course;
import com.ra.model.entity.Student;
import com.ra.service.StudentService;
import com.ra.service.impl.StudentServiceImpl;

import java.util.List;
import java.util.Scanner;

public class Main {

    private static final StudentService studentService = new StudentServiceImpl();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Main program = new Main();

        while (true) {
            System.out.println("\n================= HỆ THỐNG QUẢN LÝ WPRO =================");
            System.out.println("1. Đăng nhập với quyền Quản trị viên (Admin)");
            System.out.println("2. Đăng nhập với quyền Học viên (Student)");
            System.out.println("3. Thoát chương trình");
            System.out.println("=========================================================");
            System.out.print(" Mời bạn chọn phân hệ (1-3): ");

            String mainChoice = scanner.nextLine().trim();

            switch (mainChoice) {
                case "1":
                    System.out.println("\n--- ĐĂNG NHẬP HỆ THỐNG ADMIN ---");
                    break;

                case "2":

                    System.out.println("\n--- ĐĂNG NHẬP HỆ THỐNG HỌC VIÊN ---");
                    System.out.print("Nhập Email hoặc Số điện thoại: ");
                    String identifier = scanner.nextLine().trim();
                    System.out.print("Nhập mật khẩu: ");
                    String password = scanner.nextLine().trim();

                    Student currentStudent = studentService.loginStudent(identifier, password);

                    if (currentStudent != null) {
                        System.out.println(" Đăng nhập thành công! Chào mừng học viên: " + currentStudent.getName());
                        program.displayStudentMenu(scanner, currentStudent);
                    } else {
                        System.out.println(" Thất bại: Tài khoản hoặc mật khẩu không chính xác!");
                    }
                    break;

                case "3":
                    System.out.println(" Cảm ơn bạn đã sử dụng hệ thống! Tạm biệt.");
                    scanner.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("⚠️ Lựa chọn không hợp lệ! Vui lòng chỉ chọn từ 1 đến 3.");
                    break;
            }
        }
    }


    public void displayStudentMenu(Scanner scanner, Student currentStudent) {
        while (true) {
            System.out.println("\n============================= SUB MENU HỌC VIÊN =============================");
            System.out.println("1. Xem danh sách khóa học đã đăng ký");
            System.out.println("2. Tìm kiếm khóa học đã đăng ký theo tên");
            System.out.println("3. Sắp xếp khóa học đã đăng ký");
            System.out.println("4. Đăng ký khóa học mới");
            System.out.println("5. Hủy đăng ký khóa học");
            System.out.println("6. Thay đổi mật khẩu");
            System.out.println("0. Đăng xuất (Quay về menu chính)");
            System.out.println("=============================================================================");
            System.out.print(" Mời bạn chọn chức năng (0-6): ");

            int choice = -1;
            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println(" Lỗi: Vui lòng nhập vào một số nguyên hợp lệ từ 0 đến 6!");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.println("\n--- [1] DANH SÁCH KHÓA HỌC ĐÃ ĐĂNG KÝ ---");
                    List<Course> enrolledCourses = studentService.getEnrolledCourses(currentStudent.getId());
                    if (enrolledCourses.isEmpty()) {
                        System.out.println("ℹ Bạn chưa tham gia hoặc đăng ký khóa học nào.");
                    } else {
                        enrolledCourses.forEach(course -> System.out.println(course.toString()));
                    }
                    break;

                case 2:
                    System.out.println("\n--- [2] TÌM KIẾM KHÓA HỌC THEO TÊN ---");
                    System.out.print("Nhập tên khóa học cần tìm: ");
                    String keyword = scanner.nextLine().trim();
                    List<Course> searchResults = studentService.searchEnrolledCourseByName(currentStudent.getId(), keyword);
                    if (searchResults.isEmpty()) {
                        System.out.println(" Không tìm thấy khóa học nào phù hợp.");
                    } else {
                        searchResults.forEach(course -> System.out.println(course.toString()));
                    }
                    break;

                case 3:
                    System.out.println("\n--- [3] SẮP XẾP KHÓA HỌC ---");
                    System.out.print("Chọn tiêu chí sắp xếp (1 - Theo Tên, 2 - Mặc định): ");
                    String sortChoice = scanner.nextLine().trim();
                    String sortBy = sortChoice.equals("1") ? "name" : "id";

                    System.out.print("Chọn thứ tự (1 - Tăng dần, 2 - Giảm dần): ");
                    String orderChoice = scanner.nextLine().trim();
                    boolean ascending = orderChoice.equals("1");

                    List<Course> sortedCourses = studentService.sortEnrolledCourses(currentStudent.getId(), sortBy, ascending);
                    sortedCourses.forEach(course -> System.out.println(course.toString()));
                    break;

                case 4:
                    System.out.println("\n--- [4] ĐĂNG KÝ KHÓA HỌC MỚI ---");
                    int courseIdToRegister = -1;
                    while (true) {
                        System.out.print("Nhập mã ID khóa học muốn đăng ký: ");
                        try {
                            courseIdToRegister = Integer.parseInt(scanner.nextLine().trim());
                            break;
                        } catch (NumberFormatException e) {
                            System.out.println(" Lỗi: Mã khóa học phải là số!");
                        }
                    }
                    boolean isRegSuccess = studentService.registerCourse(currentStudent.getId(), courseIdToRegister);
                    if (isRegSuccess) {
                        System.out.println(" Đăng ký thành công! Trạng thái: PENDING (Chờ phê duyệt).");
                    }
                    break;

                case 5:
                    System.out.println("\n--- [5] HỦY ĐĂNG KÝ KHÓA HỌC ---");
                    int courseIdToCancel = -1;
                    while (true) {
                        System.out.print("Nhập mã ID khóa học muốn hủy: ");
                        try {
                            courseIdToCancel = Integer.parseInt(scanner.nextLine().trim());
                            break;
                        } catch (NumberFormatException e) {
                            System.out.println(" Lỗi: Mã khóa học phải là số!");
                        }
                    }
                    boolean isCancelSuccess = studentService.cancelEnrollment(currentStudent.getId(), courseIdToCancel);
                    if (isCancelSuccess) {
                        System.out.println(" Đã gửi yêu cầu hủy đăng ký khóa học thành công.");
                    }
                    break;

                case 6:
                    System.out.println("\n--- [6] THAY ĐỔI MẬT KHẨU ---");
                    System.out.print("Nhập mật khẩu hiện tại (Mật khẩu cũ): ");
                    String oldPass = scanner.nextLine().trim();
                    System.out.print("Nhập mật khẩu mới: ");
                    String newPass = scanner.nextLine().trim();

                    boolean isUpdateSuccess = studentService.updatePassword(currentStudent.getId(), oldPass, newPass);
                    if (isUpdateSuccess) {
                        System.out.println(" Thay đổi mật khẩu thành công!");
                    }
                    break;

                case 0:
                    System.out.println(" Đang đăng xuất tài khoản học viên...");
                    return;

                default:
                    System.out.println("Lựa chọn không hợp lệ! Vui lòng chọn các phím số từ 0 đến 6.");
                    break;
            }
        }
    }
}
