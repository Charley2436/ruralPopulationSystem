// OperatorService.java
package com.rural.population.service;

import com.rural.population.dao.OperatorDao;
import com.rural.population.entity.Operator;
import com.rural.population.util.ValidationUtil;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class OperatorService {
    private OperatorDao operatorDao = new OperatorDao();
    private Scanner scanner = new Scanner(System.in);

    // 增加操作员
    public boolean addOperator() {
        System.out.println("\n=== 增加操作员 ===");

        try {
            System.out.print("用户名: ");
            String username = scanner.nextLine();

            if (!ValidationUtil.isNotEmpty(username)) {
                System.out.println("错误：用户名不能为空！");
                return false;
            }

            // 检查用户名是否存在
            if (operatorDao.existsUsername(username)) {
                System.out.println("错误：该用户名已存在！");
                return false;
            }

            System.out.print("密码: ");
            String password = scanner.nextLine();

            if (!ValidationUtil.isNotEmpty(password)) {
                System.out.println("错误：密码不能为空！");
                return false;
            }

            System.out.print("确认密码: ");
            String confirmPassword = scanner.nextLine();

            if (!password.equals(confirmPassword)) {
                System.out.println("错误：两次输入的密码不一致！");
                return false;
            }

            System.out.print("姓名: ");
            String name = scanner.nextLine();

            if (!ValidationUtil.isValidName(name)) {
                System.out.println("错误：请输入有效的中文姓名(2-10个汉字)！");
                return false;
            }

            System.out.print("身份证号: ");
            String idCard = scanner.nextLine();

            if (!ValidationUtil.isValidIdCard(idCard)) {
                System.out.println("错误：请输入有效的身份证号！");
                return false;
            }

            // 检查身份证号是否存在
            if (operatorDao.existsIdCard(idCard)) {
                System.out.println("错误：该身份证号已存在！");
                return false;
            }

            System.out.print("性别(男/女): ");
            String gender = scanner.nextLine();

            if (!ValidationUtil.isValidGender(gender)) {
                System.out.println("错误：性别必须是'男'或'女'！");
                return false;
            }

            System.out.print("家庭住址: ");
            String address = scanner.nextLine();

            System.out.print("手机号: ");
            String phone = scanner.nextLine();

            if (!ValidationUtil.isValidPhone(phone)) {
                System.out.println("错误：请输入有效的手机号！");
                return false;
            }

            System.out.print("邮箱: ");
            String email = scanner.nextLine();

            if (ValidationUtil.isNotEmpty(email) && !ValidationUtil.isValidEmail(email)) {
                System.out.println("错误：请输入有效的邮箱！");
                return false;
            }

            System.out.print("工作地区ID (输入0表示未分配): ");
            String regionIdStr = scanner.nextLine();
            Integer workRegionId = null;

            if (ValidationUtil.isNotEmpty(regionIdStr)) {
                try {
                    int regionId = Integer.parseInt(regionIdStr);
                    if (regionId != 0) {
                        workRegionId = regionId;
                    }
                } catch (NumberFormatException e) {
                    System.out.println("错误：请输入有效的地区ID！");
                    return false;
                }
            }

            System.out.print("是否管理员？(y/n): ");
            String isAdminStr = scanner.nextLine();
            Boolean isAdmin = "y".equalsIgnoreCase(isAdminStr);

            System.out.print("确认添加吗？(y/n): ");
            String confirm = scanner.nextLine();

            if ("y".equalsIgnoreCase(confirm)) {
                Operator operator = new Operator(username, password, name, idCard, gender, isAdmin);
                operator.setAddress(address);
                operator.setPhone(phone);
                operator.setEmail(email);
                operator.setWorkRegionId(workRegionId);

                if (operatorDao.addOperator(operator)) {
                    System.out.println("操作员添加成功！");
                } else {
                    System.out.println("操作员添加失败！");
                }
            } else {
                System.out.println("已取消添加操作。");
            }
        } catch (SQLException e) {
            System.out.println("数据库错误: " + e.getMessage());
        }
        return false;
    }

    // 删除操作员
    public void deleteOperator() {
        System.out.println("\n=== 删除操作员 ===");
        showAllOperators();

        try {
            System.out.print("请输入要删除的操作员ID: ");
            String idStr = scanner.nextLine();

            if (!ValidationUtil.isNotEmpty(idStr)) {
                System.out.println("错误：ID不能为空！");
                return;
            }

            int id;
            try {
                id = Integer.parseInt(idStr);
            } catch (NumberFormatException e) {
                System.out.println("错误：请输入有效的数字ID！");
                return;
            }

            System.out.print("确认删除吗？(y/n): ");
            String confirm = scanner.nextLine();

            if ("y".equalsIgnoreCase(confirm)) {
                if (operatorDao.deleteOperator(id)) {
                    System.out.println("操作员删除成功！");
                } else {
                    System.out.println("操作员删除失败！");
                }
            } else {
                System.out.println("已取消删除操作。");
            }
        } catch (SQLException e) {
            System.out.println("错误: " + e.getMessage());
        }
    }

    // 显示所有操作员
    public void showAllOperators() {
        System.out.println("\n=== 所有操作员 ===");

        try {
            List<Operator> list = operatorDao.getAllOperators();

            if (list.isEmpty()) {
                System.out.println("暂无操作员数据。");
                return;
            }

            System.out.println("ID\t用户名\t姓名\t性别\t手机号\t\t地区\t\t管理员");
            System.out.println("---------------------------------------------------------------------------");
            for (Operator op : list) {
                System.out.printf("%d\t%s\t%s\t%s\t%s\t%s\t%s\n",
                        op.getId(), op.getUsername(), op.getName(),
                        op.getGender(), op.getPhone(),
                        op.getWorkRegionName() != null ? op.getWorkRegionName() : "未分配",
                        op.isAdmin() ? "是" : "否");
            }

            System.out.println("总计: " + list.size() + " 个操作员");
        } catch (SQLException e) {
            System.out.println("数据库错误: " + e.getMessage());
        }
    }

    // 修改操作员
    public void updateOperator() {
        System.out.println("\n=== 修改操作员 ===");
        showAllOperators();

        try {
            System.out.print("请输入要修改的操作员ID: ");
            String idStr = scanner.nextLine();

            if (!ValidationUtil.isNotEmpty(idStr)) {
                System.out.println("错误：ID不能为空！");
                return;
            }

            int id;
            try {
                id = Integer.parseInt(idStr);
            } catch (NumberFormatException e) {
                System.out.println("错误：请输入有效的数字ID！");
                return;
            }

            Operator operator = operatorDao.getOperatorById(id);
            if (operator == null) {
                System.out.println("错误：未找到该操作员！");
                return;
            }

            System.out.println("当前信息:");
            System.out.println("用户名: " + operator.getUsername());
            System.out.println("姓名: " + operator.getName());
            System.out.println("身份证号: " + operator.getIdCard());
            System.out.println("性别: " + operator.getGender());
            System.out.println("手机号: " + operator.getPhone());
            System.out.println("邮箱: " + (operator.getEmail() != null ? operator.getEmail() : ""));
            System.out.println("地区: " + (operator.getWorkRegionName() != null ? operator.getWorkRegionName() : "未分配"));
            System.out.println("管理员: " + (operator.isAdmin() ? "是" : "否"));

            System.out.println("\n请输入新信息（直接回车保持原值）:");

            System.out.print("用户名[" + operator.getUsername() + "]: ");
            String username = scanner.nextLine();
            if (ValidationUtil.isNotEmpty(username)) {
                operator.setUsername(username);
            }

            System.out.print("密码（留空不修改）: ");
            String password = scanner.nextLine();
            if (ValidationUtil.isNotEmpty(password)) {
                System.out.print("确认密码: ");
                String confirmPassword = scanner.nextLine();

                if (!password.equals(confirmPassword)) {
                    System.out.println("错误：两次输入的密码不一致！");
                    return;
                }
                operator.setPassword(password);
            }

            System.out.print("姓名[" + operator.getName() + "]: ");
            String name = scanner.nextLine();
            if (ValidationUtil.isNotEmpty(name)) {
                operator.setName(name);
            }

            System.out.print("身份证号[" + operator.getIdCard() + "]: ");
            String idCard = scanner.nextLine();
            if (ValidationUtil.isNotEmpty(idCard)) {
                operator.setIdCard(idCard);
            }

            System.out.print("性别[" + operator.getGender() + "]: ");
            String gender = scanner.nextLine();
            if (ValidationUtil.isNotEmpty(gender)) {
                operator.setGender(gender);
            }

            System.out.print("手机号[" + operator.getPhone() + "]: ");
            String phone = scanner.nextLine();
            if (ValidationUtil.isNotEmpty(phone)) {
                operator.setPhone(phone);
            }

            System.out.print("邮箱[" + (operator.getEmail() != null ? operator.getEmail() : "") + "]: ");
            String email = scanner.nextLine();
            if (ValidationUtil.isNotEmpty(email)) {
                operator.setEmail(email);
            }

            System.out.print("工作地区ID[" + (operator.getWorkRegionId() != null ? operator.getWorkRegionId() : "0") + "]: ");
            String regionIdStr = scanner.nextLine();
            if (ValidationUtil.isNotEmpty(regionIdStr)) {
                try {
                    int regionId = Integer.parseInt(regionIdStr);
                    if (regionId == 0) {
                        operator.setWorkRegionId(null);
                    } else {
                        operator.setWorkRegionId(regionId);
                    }
                } catch (NumberFormatException e) {
                    System.out.println("错误：请输入有效的地区ID！");
                    return;
                }
            }

            System.out.print("是否管理员[" + (operator.isAdmin() ? "是" : "否") + "] (y/n): ");
            String isAdminStr = scanner.nextLine();
            if (ValidationUtil.isNotEmpty(isAdminStr)) {
                operator.setIsAdmin("y".equalsIgnoreCase(isAdminStr));
            }

            System.out.print("确认修改吗？(y/n): ");
            String confirm = scanner.nextLine();

            if ("y".equalsIgnoreCase(confirm)) {
                if (operatorDao.updateOperator(operator)) {
                    System.out.println("操作员修改成功！");
                } else {
                    System.out.println("操作员修改失败！");
                }
            } else {
                System.out.println("已取消修改操作。");
            }
        } catch (SQLException e) {
            System.out.println("数据库错误: " + e.getMessage());
        }
    }

    // 验证登录
    public Operator validateLogin(String username, String password) {
        try {
            return operatorDao.validateLogin(username, password);
        } catch (SQLException e) {
            System.out.println("登录验证错误: " + e.getMessage());
            return null;
        }
    }

    // 修改密码
    // 修正 OperatorService.java 中的 changePassword 方法
    public boolean changePassword(int operatorId, String oldPassword, String newPassword) {
        try {
            Operator operator = operatorDao.getOperatorById(operatorId);
            if (operator == null) {
                System.out.println("错误：操作员不存在！");
                return false;
            }

            // 方法1：使用 validateLogin 检查旧密码（需要先获取用户名）
            Operator checkedOperator = operatorDao.validateLogin(operator.getUsername(), oldPassword);
            if (checkedOperator == null) {
                System.out.println("错误：原密码不正确！");
                return false;
            }

            // 方法2：使用新增的 checkPassword 方法
        /*
        if (!operatorDao.checkPassword(operatorId, oldPassword)) {
            System.out.println("错误：原密码不正确！");
            return false;
        }
        */

            // 方法3：使用新增的 validateCredentials 方法
        /*
        if (!operatorDao.validateCredentials(operator.getUsername(), oldPassword)) {
            System.out.println("错误：原密码不正确！");
            return false;
        }
        */

            return operatorDao.changePassword(operatorId, newPassword);
        } catch (SQLException e) {
            System.out.println("修改密码错误: " + e.getMessage());
            return false;
        }
    }

    public boolean deleteOperator(int id) {
                return false;
    }

    public List<Operator> getAllOperators() {
            return null;
    }

    public boolean addOperator(Operator operator) {
            return false;
    }

    public boolean updateOperator(boolean operator) {
            return false;
    }

    public Operator getOperatorById(int id) {
            return null;
    }

    public boolean updateOperator(Operator operator) {
            return false;
    }
}