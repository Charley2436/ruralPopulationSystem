// OperatorView.java
package com.rural.population.view;

import com.rural.population.service.*;
import java.util.Scanner;

public class OperatorView {
    private Scanner scanner = new Scanner(System.in);
    private HouseholdService householdService = new HouseholdService();
    private FamilyMemberService familyMemberService = new FamilyMemberService();
    private OperatorService operatorService = new OperatorService();
    private int currentOperatorId;

    public OperatorView(int operatorId) {
        this.currentOperatorId = operatorId;
    }

    public void showOperatorMenu() {
        while (true) {
            System.out.println("\n======= 农村人口统计系统 - 操作员界面 =======");
            System.out.println("1. 户头管理");
            System.out.println("2. 家庭成员管理");
            System.out.println("3. 查看我的户头");
            System.out.println("4. 查看统计数据");
            System.out.println("5. 修改我的密码");
            System.out.println("6. 返回登录界面");
            System.out.println("7. 退出系统");
            System.out.print("请选择操作: ");

            String choiceStr = scanner.nextLine();

            if (!com.rural.population.util.ValidationUtil.isNotEmpty(choiceStr)) {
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
                    showHouseholdMenu();
                    break;
                case 2:
                    showFamilyMemberMenu();
                    break;
                case 3:
                    showMyHouseholds();
                    break;
                case 4:
                    showMyStatistics();
                    break;
                case 5:
                    changeMyPassword();
                    break;
                case 6:
                    System.out.println("返回登录界面...");
                    return;
                case 7:
                    System.out.println("感谢使用，再见！");
                    System.exit(0);
                default:
                    System.out.println("无效选择，请重新输入！");
            }
        }
    }

    private void showHouseholdMenu() {
        while (true) {
            System.out.println("\n=== 户头管理 ===");
            System.out.println("1. 增加户头");
            System.out.println("2. 删除户头");
            System.out.println("3. 显示我的户头");
            System.out.println("4. 查看户头详情");
            System.out.println("5. 修改户头");
            System.out.println("6. 搜索户头");
            System.out.println("7. 返回上级菜单");
            System.out.print("请选择操作: ");

            String choiceStr = scanner.nextLine();

            if (!com.rural.population.util.ValidationUtil.isNotEmpty(choiceStr)) {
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
                    householdService.addHousehold(currentOperatorId);
                    break;
                case 2:
                    householdService.deleteHousehold();
                    break;
                case 3:
                    showMyHouseholds();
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
            System.out.println("3. 显示家庭成员");
            System.out.println("4. 查看家庭成员详情");
            System.out.println("5. 修改家庭成员");
            System.out.println("6. 搜索家庭成员");
            System.out.println("7. 查看户头的家庭成员");
            System.out.println("8. 返回上级菜单");
            System.out.print("请选择操作: ");

            String choiceStr = scanner.nextLine();

            if (!com.rural.population.util.ValidationUtil.isNotEmpty(choiceStr)) {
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
                    familyMemberService.showFamilyMembersByHousehold();
                    break;
                case 8:
                    return;
                default:
                    System.out.println("无效选择！");
            }
        }
    }

    private void showMyHouseholds() {
        System.out.println("\n=== 我的户头 ===");

        try {
            var households = householdService.getHouseholdsByOperatorId(currentOperatorId);

            if (households.isEmpty()) {
                System.out.println("暂无您管理的户头信息。");
                return;
            }

            System.out.println("ID\t户主姓名\t身份证号\t\t性别\t家庭人口\t联系电话\t\t贫困类型");
            System.out.println("-----------------------------------------------------------------------------------------");
            for (var h : households) {
                System.out.printf("%d\t%s\t%s\t%s\t%d\t%s\t%s\n",
                        h.getId(), h.getHouseholderName(),
                        h.getIdCard().length() > 10 ? h.getIdCard().substring(0, 10) + "..." : h.getIdCard(),
                        h.getGender(), h.getFamilySize(), h.getPhone(),
                        h.getPovertyTypeName() != null ? h.getPovertyTypeName() : "未知");
            }

            System.out.println("总计: " + households.size() + " 个户头");
        } catch (Exception e) {
            System.out.println("获取户头信息错误: " + e.getMessage());
        }
    }

    private void showMyStatistics() {
        System.out.println("\n=== 我的统计数据 ===");

        try {
            var households = householdService.getHouseholdsByOperatorId(currentOperatorId);

            System.out.println("您管理的户头数量: " + households.size());

            // 统计各类贫困家庭
            int[] typeCounts = new int[10]; // 假设最多10种贫困类型
            int totalFamilyMembers = 0;

            for (var h : households) {
                if (h.getPovertyTypeId() != null && h.getPovertyTypeId() > 0 && h.getPovertyTypeId() < 10) {
                    typeCounts[h.getPovertyTypeId()]++;
                }

                if (h.getFamilySize() != null) {
                    totalFamilyMembers += h.getFamilySize();
                }
            }

            System.out.println("您管理的总人口数: " + totalFamilyMembers);

            // 显示贫困类型分布（如果有的话）
            boolean hasPovertyStats = false;
            for (int i = 0; i < typeCounts.length; i++) {
                if (typeCounts[i] > 0) {
                    hasPovertyStats = true;
                    break;
                }
            }

            if (hasPovertyStats) {
                System.out.println("\n贫困类型分布:");
                // 这里可以进一步获取贫困类型名称
            }

        } catch (Exception e) {
            System.out.println("获取统计数据错误: " + e.getMessage());
        }
    }

    private void changeMyPassword() {
        System.out.println("\n=== 修改我的密码 ===");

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

        System.out.print("确认修改密码吗？(y/n): ");
        String confirm = scanner.nextLine();

        if ("y".equalsIgnoreCase(confirm)) {
            if (operatorService.changePassword(currentOperatorId, oldPassword, newPassword)) {
                System.out.println("密码修改成功！");
            } else {
                System.out.println("密码修改失败！");
            }
        } else {
            System.out.println("已取消修改操作。");
        }
    }
}