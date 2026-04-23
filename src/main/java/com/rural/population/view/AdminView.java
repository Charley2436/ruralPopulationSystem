// AdminView.java
package com.rural.population.view;

import com.rural.population.dao.*;
import com.rural.population.service.*;
import com.rural.population.util.ValidationUtil;

import java.util.Scanner;

public class AdminView {
    private Scanner scanner = new Scanner(System.in);
    private PovertyTypeService povertyTypeService = new PovertyTypeService();
    private RegionService regionService = new RegionService();
    private OperatorService operatorService = new OperatorService();
    private HouseholdService householdService = new HouseholdService();
    private FamilyMemberService familyMemberService = new FamilyMemberService();

    public void showAdminMenu() {
        while (true) {
            System.out.println("\n======= 农村人口统计系统 - 管理员界面 =======");
            System.out.println("1. 贫困种类管理");
            System.out.println("2. 地区管理");
            System.out.println("3. 操作员管理");
            System.out.println("4. 户头管理");
            System.out.println("5. 家庭成员管理");
            System.out.println("6. 查看统计数据");
            System.out.println("7. 修改我的密码");
            System.out.println("8. 返回登录界面");
            System.out.println("9. 退出系统");
            System.out.print("请选择操作: ");

            String choiceStr = scanner.nextLine();

            if (!ValidationUtil.isNotEmpty(choiceStr)) {
                System.out.println("错误：请选择有效的操作！");
                continue;
            }

            int choice;
            try {
                choice = Integer.parseInt(choiceStr);
            } catch (NumberFormatException e) {
                System.out.println("错误：请输入数字！");
                continue;
            }

            switch (choice) {
                case 1:
                    showPovertyTypeMenu();
                    break;
                case 2:
                    showRegionMenu();
                    break;
                case 3:
                    showOperatorMenu();
                    break;
                case 4:
                    showHouseholdMenu(-1); // -1表示管理员可以查看所有户头
                    break;
                case 5:
                    showFamilyMemberMenu();
                    break;
                case 6:
                    showStatistics();
                    break;
                case 7:
                    changePassword();
                    break;
                case 8:
                    System.out.println("返回登录界面...");
                    return;
                case 9:
                    System.out.println("感谢使用，再见！");
                    System.exit(0);
                default:
                    System.out.println("无效选择，请重新输入！");
            }
        }
    }

    private void showPovertyTypeMenu() {
        while (true) {
            System.out.println("\n=== 贫困种类管理 ===");
            System.out.println("1. 增加贫困种类");
            System.out.println("2. 删除贫困种类");
            System.out.println("3. 显示贫困种类");
            System.out.println("4. 修改贫困种类");
            System.out.println("5. 返回上级菜单");
            System.out.print("请选择操作: ");

            String choiceStr = scanner.nextLine();

            if (!ValidationUtil.isNotEmpty(choiceStr)) {
                System.out.println("错误：请选择有效的操作！");
                continue;
            }

            int choice;
            try {
                choice = Integer.parseInt(choiceStr);
            } catch (NumberFormatException e) {
                System.out.println("错误：请输入数字！");
                continue;
            }

            switch (choice) {
                case 1:
                    povertyTypeService.addPovertyType();
                    break;
                case 2:
                    povertyTypeService.deletePovertyType();
                    break;
                case 3:
                    povertyTypeService.showAllPovertyTypes();
                    break;
                case 4:
                    povertyTypeService.updatePovertyType();
                    break;
                case 5:
                    return;
                default:
                    System.out.println("无效选择！");
            }
        }
    }

    private void showRegionMenu() {
        while (true) {
            System.out.println("\n=== 地区管理 ===");
            System.out.println("1. 增加地区");
            System.out.println("2. 删除地区");
            System.out.println("3. 显示地区");
            System.out.println("4. 修改地区");
            System.out.println("5. 查看地区树状结构");
            System.out.println("6. 返回上级菜单");
            System.out.print("请选择操作: ");

            String choiceStr = scanner.nextLine();

            if (!ValidationUtil.isNotEmpty(choiceStr)) {
                System.out.println("错误：请选择有效的操作！");
                continue;
            }

            int choice;
            try {
                choice = Integer.parseInt(choiceStr);
            } catch (NumberFormatException e) {
                System.out.println("错误：请输入数字！");
                continue;
            }

            switch (choice) {
                case 1:
                    regionService.addRegion();
                    break;
                case 2:
                    regionService.deleteRegion();
                    break;
                case 3:
                    regionService.showAllRegions();
                    break;
                case 4:
                    regionService.updateRegion();
                    break;
                case 5:
                    regionService.showRegionTree();
                    break;
                case 6:
                    return;
                default:
                    System.out.println("无效选择！");
            }
        }
    }

    private void showOperatorMenu() {
        while (true) {
            System.out.println("\n=== 操作员管理 ===");
            System.out.println("1. 增加操作员");
            System.out.println("2. 删除操作员");
            System.out.println("3. 显示操作员");
            System.out.println("4. 修改操作员");
            System.out.println("5. 返回上级菜单");
            System.out.print("请选择操作: ");

            String choiceStr = scanner.nextLine();

            if (!ValidationUtil.isNotEmpty(choiceStr)) {
                System.out.println("错误：请选择有效的操作！");
                continue;
            }

            int choice;
            try {
                choice = Integer.parseInt(choiceStr);
            } catch (NumberFormatException e) {
                System.out.println("错误：请输入数字！");
                continue;
            }

            switch (choice) {
                case 1:
                    int id = 0;
                    operatorService.addOperator();
                    break;
                case 2:
                    operatorService.deleteOperator();
                    break;
                case 3:
                    operatorService.showAllOperators();
                    break;
                case 4:
                    operatorService.updateOperator();
                    break;
                case 5:
                    return;
                default:
                    System.out.println("无效选择！");
            }
        }
    }

    private void showHouseholdMenu(int operatorId) {
        while (true) {
            System.out.println("\n=== 户头管理 ===");
            System.out.println("1. 增加户头");
            System.out.println("2. 删除户头");
            System.out.println("3. 显示所有户头");
            System.out.println("4. 查看户头详情");
            System.out.println("5. 修改户头");
            System.out.println("6. 搜索户头");
            System.out.println("7. 查看统计");
            System.out.println("8. 返回上级菜单");
            System.out.print("请选择操作: ");

            String choiceStr = scanner.nextLine();

            if (!ValidationUtil.isNotEmpty(choiceStr)) {
                System.out.println("错误：请选择有效的操作！");
                continue;
            }

            int choice;
            try {
                choice = Integer.parseInt(choiceStr);
            } catch (NumberFormatException e) {
                System.out.println("错误：请输入数字！");
                continue;
            }

            switch (choice) {
                case 1:
                    householdService.addHousehold(operatorId);
                    break;
                case 2:
                    householdService.deleteHousehold();
                    break;
                case 3:
                    householdService.showAllHouseholds();
                    break;
                case 4:
                    householdService.showHouseholdDetails();
                    break;
                case 5:
                    householdService.updateHousehold();
                    break;
                case 6:
                    householdService.searchHouseholds();
                    break;
                case 7:
                    householdService.showStatistics();
                    break;
                case 8:
                    return;
                default:
                    System.out.println("无效选择！");
            }
        }
    }

    private void showFamilyMemberMenu() {
        while (true) {
            System.out.println("\n=== 家庭成员管理 ===");
            System.out.println("1. 增加家庭成员");
            System.out.println("2. 删除家庭成员");
            System.out.println("3. 显示所有家庭成员");
            System.out.println("4. 查看家庭成员详情");
            System.out.println("5. 修改家庭成员");
            System.out.println("6. 搜索家庭成员");
            System.out.println("7. 查看家庭成员统计");
            System.out.println("8. 查看户头的家庭成员");
            System.out.println("9. 返回上级菜单");
            System.out.print("请选择操作: ");

            String choiceStr = scanner.nextLine();

            if (!ValidationUtil.isNotEmpty(choiceStr)) {
                System.out.println("错误：请选择有效的操作！");
                continue;
            }

            int choice;
            try {
                choice = Integer.parseInt(choiceStr);
            } catch (NumberFormatException e) {
                System.out.println("错误：请输入数字！");
                continue;
            }

            switch (choice) {
                case 1:
                    familyMemberService.addFamilyMember();
                    break;
                case 2:
                    familyMemberService.deleteFamilyMember();
                    break;
                case 3:
                    familyMemberService.showAllFamilyMembers();
                    break;
                case 4:
                    familyMemberService.showFamilyMemberDetails();
                    break;
                case 5:
                    familyMemberService.updateFamilyMember();
                    break;
                case 6:
                    familyMemberService.searchFamilyMembers();
                    break;
                case 7:
                    familyMemberService.showStatistics();
                    break;
                case 8:
                    familyMemberService.showFamilyMembersByHousehold();
                    break;
                case 9:
                    return;
                default:
                    System.out.println("无效选择！");
            }
        }
    }

    private void showStatistics() {
        System.out.println("\n=== 系统统计数据 ===");

        try {
            // 这里可以显示各种统计数据
            System.out.println("系统统计信息：");

            // 显示各种数量统计
            PovertyTypeService ptService = new PovertyTypeService();
            RegionService rService = new RegionService();
            OperatorService oService = new OperatorService();
            HouseholdService hService = new HouseholdService();
            FamilyMemberService fmService = new FamilyMemberService();

            // 贫困种类数量
            System.out.println("1. 贫困种类数量: " + (new PovertyTypeDao()).getPovertyTypeCount());

            // 地区数量
            System.out.println("2. 地区数量: " + (new RegionDao()).getRegionCount());

            // 操作员数量
            System.out.println("3. 操作员数量: " + (new OperatorDao()).getOperatorCount());

            // 户头数量
            System.out.println("4. 户头数量: " + (new HouseholdDao()).getHouseholdCount());

            // 家庭成员数量
            System.out.println("5. 家庭成员数量: " + (new FamilyMemberDao()).getFamilyMemberCount());

            // 贫困类型分布
            System.out.println("\n贫困类型分布:");
            householdService.showStatistics();

        } catch (Exception e) {
            System.out.println("获取统计数据错误: " + e.getMessage());
        }
    }

    private void changePassword() {
        System.out.println("\n=== 修改密码 ===");

        System.out.print("请输入原密码: ");
        String oldPassword = scanner.nextLine();

        System.out.print("请输入新密码: ");
        String newPassword = scanner.nextLine();

        System.out.print("确认新密码: ");
        String confirmPassword = scanner.nextLine();

        if (!newPassword.equals(confirmPassword)) {
            System.out.println("错误：两次输入的新密码不一致！");
            return;
        }

        if (newPassword.length() < 6) {
            System.out.println("错误：新密码长度至少6位！");
            return;
        }

        // 这里需要获取当前管理员ID
        // 在实际应用中，应该保存登录用户的信息
        System.out.print("请输入管理员ID: ");
        String adminIdStr = scanner.nextLine();

        try {
            int adminId = Integer.parseInt(adminIdStr);

            System.out.print("确认修改密码吗？(y/n): ");
            String confirm = scanner.nextLine();

            if ("y".equalsIgnoreCase(confirm)) {
                if (operatorService.changePassword(adminId, oldPassword, newPassword)) {
                    System.out.println("密码修改成功！");
                } else {
                    System.out.println("密码修改失败！");
                }
            } else {
                System.out.println("已取消修改操作。");
            }
        } catch (NumberFormatException e) {
            System.out.println("错误：请输入有效的管理员ID！");
        }
    }
}