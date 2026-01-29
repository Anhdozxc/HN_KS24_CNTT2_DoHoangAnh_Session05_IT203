import java.util.Scanner;

public class QuanLyMSSV {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Mang luu MSSV toi da 100 phan tu
        String[] mssvList = new String[100];
        int size = 0;
        int choice;

        do {
            // Hien thi menu
            System.out.println("===== MENU QUẢN LÝ MSSV =====");
            System.out.println("1. Hien thi danh sach MSSV");
            System.out.println("2. Them moi MSSV");
            System.out.println("3. Cap nhat MSSV theo vi tri");
            System.out.println("4. Xoa MSSV");
            System.out.println("5. Tim kiem MSSV");
            System.out.println("6. Thoat");
            System.out.print("Chon chuc nang: ");

            choice = scanner.nextInt();
            scanner.nextLine(); // xu ly troi lenh
            switch (choice) {
                case 1:
                    // Hien thi danh sach
                    if (size == 0) {
                        System.out.println("Danh sách rỗng!");
                    } else {
                        for (int i = 0; i < size; i++) {
                            System.out.println((i + 1) + ". " + mssvList[i]);
                        }
                    }
                    break;

                case 2:
                    // Them moi MSSV
                    if (size == 100) {
                        System.out.println("Mang da day, khong the them!");
                        break;
                    }

                    String newMssv;
                    do {
                        System.out.print("Mời bạn nhap MSSV moi: ");
                        newMssv = scanner.nextLine();
                    } while (!newMssv.matches("B\\d{7}"));

                    mssvList[size] = newMssv;
                    size++;
                    System.out.println("Them MSSV thanh cong!");
                    break;

                case 3:
                    // Cap nhat MSSV
                    System.out.print("Mời bạn nhập vi tri cần sửa (bat dau tu 1): ");
                    int index = scanner.nextInt();
                    scanner.nextLine();

                    if (index < 1 || index > size) {
                        System.out.println("Vi tri khong hop le!");
                        break;
                    }

                    String updateMssv;
                    do {
                        System.out.print("Mời bạn nhap MSSV moi: ");
                        updateMssv = scanner.nextLine();
                    } while (!updateMssv.matches("B\\d{7}"));

                    mssvList[index - 1] = updateMssv;
                    System.out.println("Cap nhat thanh cong!");
                    break;

                case 4:
                    // Xoa MSSV
                    System.out.print("Mời bạn nhap MSSV can xoa: ");
                    String deleteMssv = scanner.nextLine();
                    int foundIndex = -1;

                    for (int i = 0; i < size; i++) {
                        if (mssvList[i].equals(deleteMssv)) {
                            foundIndex = i;
                            break;
                        }
                    }

                    if (foundIndex == -1) {
                        System.out.println("Khong tim thay MSSV!");
                    } else {
                        for (int i = foundIndex; i < size - 1; i++) {
                            mssvList[i] = mssvList[i + 1];
                        }
                        size--;
                        System.out.println("Xoa MSSV thanh cong!");
                    }
                    break;

                case 5:
                    // Tim kiem MSSV
                    System.out.print("Mời bạn nhập chuỗi can tim: ");
                    String keyword = scanner.nextLine().toLowerCase();
                    boolean found = false;

                    for (int i = 0; i < size; i++) {
                        if (mssvList[i].toLowerCase().contains(keyword)) {
                            System.out.println(mssvList[i]);
                            found = true;
                        }
                    }

                    if (!found) {
                        System.out.println("Khong tim thay MSSV phu hop!");
                    }
                    break;
                case 6:
                    System.out.println("Thoat chuong trinh!");
                    break;

                default:
                    System.out.println("Lua chon khong hop le!");
            }

        } while (choice != 6);

        scanner.close();
    }
}
