// FamilyMemberService.java
package com.rural.population.service;

import com.rural.population.dao.FamilyMemberDao;
import com.rural.population.dao.HouseholdDao;
import com.rural.population.entity.FamilyMember;
import com.rural.population.util.ValidationUtil;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class FamilyMemberService {
    private FamilyMemberDao familyMemberDao = new FamilyMemberDao();
    private HouseholdDao householdDao = new HouseholdDao();
    private Scanner scanner = new Scanner(System.in);

    // 增加家庭成员（命令行版本）
    public void addFamilyMember() {
        System.out.println("\n=== 增加家庭成员 ===");

        try {
            // 显示户头供选择
            System.out.println("现有户头:");
            HouseholdService householdService = new HouseholdService();
            householdService.showAllHouseholds();

            System.out.print("户头ID: ");
            String householdIdStr = scanner.nextLine();

            if (!ValidationUtil.isNotEmpty(householdIdStr)) {
                System.out.println("错误：户头ID不能为空！");
                return;
            }

            int householdId;
            try {
                householdId = Integer.parseInt(householdIdStr);
            } catch (NumberFormatException e) {
                System.out.println("错误：请输入有效的户头ID！");
                return;
            }

            // 验证户头是否存在
            if (householdDao.getHouseholdById(householdId) == null) {
                System.out.println("错误：户头不存在！");
                return;
            }

            System.out.print("姓名: ");
            String name = scanner.nextLine();

            if (!ValidationUtil.isValidName(name)) {
                System.out.println("错误：请输入有效的中文姓名(2-10个汉字)！");
                return;
            }

            System.out.print("身份证号: ");
            String idCard = scanner.nextLine();

            if (!ValidationUtil.isValidIdCard(idCard)) {
                System.out.println("错误：请输入有效的身份证号！");
                return;
            }

            // 检查身份证号是否存在
            if (familyMemberDao.existsIdCard(idCard)) {
                System.out.println("错误：该身份证号已存在！");
                return;
            }

            System.out.print("性别(男/女): ");
            String gender = scanner.nextLine();

            if (!ValidationUtil.isValidGender(gender)) {
                System.out.println("错误：性别必须是'男'或'女'！");
                return;
            }

            System.out.print("与户主关系: ");
            String relation = scanner.nextLine();

            if (!ValidationUtil.isNotEmpty(relation)) {
                System.out.println("错误：与户主关系不能为空！");
                return;
            }

            System.out.print("家庭住址: ");
            String address = scanner.nextLine();

            System.out.print("手机号: ");
            String phone = scanner.nextLine();

            if (ValidationUtil.isNotEmpty(phone) && !ValidationUtil.isValidPhone(phone)) {
                System.out.println("错误：请输入有效的手机号！");
                return;
            }

            System.out.print("工作单位: ");
            String workUnit = scanner.nextLine();

            System.out.print("确认添加吗？(y/n): ");
            String confirm = scanner.nextLine();

            if ("y".equalsIgnoreCase(confirm)) {
                FamilyMember member = new FamilyMember(householdId, name, idCard, gender, relation);
                member.setAddress(address);
                member.setPhone(phone);
                member.setWorkUnit(workUnit);

                if (familyMemberDao.addFamilyMember(member)) {
                    System.out.println("家庭成员添加成功！");
                } else {
                    System.out.println("家庭成员添加失败！");
                }
            } else {
                System.out.println("已取消添加操作。");
            }
        } catch (SQLException e) {
            System.out.println("数据库错误: " + e.getMessage());
        }
    }

    // 增加家庭成员（Panel调用版本）
    public boolean addFamilyMember(FamilyMember member) throws SQLException {
        if (member == null) {
            throw new IllegalArgumentException("家庭成员信息不能为空");
        }

        // 验证户头是否存在
        if (householdDao.getHouseholdById(member.getHouseholdId()) == null) {
            throw new IllegalArgumentException("户头不存在");
        }

        // 检查身份证号是否存在
        if (familyMemberDao.existsIdCard(member.getIdCard())) {
            throw new IllegalArgumentException("该身份证号已存在");
        }

        return familyMemberDao.addFamilyMember(member);
    }

    // 删除家庭成员（命令行版本）
    public void deleteFamilyMember() {
        System.out.println("\n=== 删除家庭成员 ===");
        showAllFamilyMembers();

        try {
            System.out.print("请输入要删除的家庭成员ID: ");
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
                if (familyMemberDao.deleteFamilyMember(id)) {
                    System.out.println("家庭成员删除成功！");
                } else {
                    System.out.println("家庭成员删除失败！");
                }
            } else {
                System.out.println("已取消删除操作。");
            }
        } catch (SQLException e) {
            System.out.println("错误: " + e.getMessage());
        }
    }

    // 删除家庭成员（Panel调用版本）
    public boolean deleteFamilyMember(int id) throws SQLException {
        if (id <= 0) {
            throw new IllegalArgumentException("ID必须大于0");
        }

        FamilyMember member = familyMemberDao.getFamilyMemberById(id);
        if (member == null) {
            throw new IllegalArgumentException("未找到该家庭成员");
        }

        return familyMemberDao.deleteFamilyMember(id);
    }

    // 显示所有家庭成员（命令行版本）
    public void showAllFamilyMembers() {
        System.out.println("\n=== 所有家庭成员 ===");

        try {
            List<FamilyMember> members = familyMemberDao.getAllFamilyMembers();

            if (members.isEmpty()) {
                System.out.println("暂无家庭成员数据。");
                return;
            }

            System.out.println("ID\t姓名\t身份证号\t\t性别\t与户主关系\t联系电话\t\t工作单位");
            System.out.println("-------------------------------------------------------------------------------------------------");
            for (FamilyMember member : members) {
                System.out.printf("%d\t%s\t%s\t%s\t%s\t\t%s\t%s\n",
                        member.getId(), member.getName(),
                        member.getIdCard().length() > 10 ? member.getIdCard().substring(0, 10) + "..." : member.getIdCard(),
                        member.getGender(), member.getRelationToHouseholder(),
                        member.getPhone() != null ? member.getPhone() : "无",
                        member.getWorkUnit() != null ? member.getWorkUnit() : "无");
            }

            System.out.println("总计: " + members.size() + " 个家庭成员");
        } catch (SQLException e) {
            System.out.println("数据库错误: " + e.getMessage());
        }
    }

    // 获取所有家庭成员（Panel调用版本）
    public List<FamilyMember> getAllFamilyMembers() throws SQLException {
        return familyMemberDao.getAllFamilyMembers();
    }

    // 显示家庭成员详情（命令行版本）
    public void showFamilyMemberDetails() {
        System.out.println("\n=== 查看家庭成员详情 ===");

        try {
            System.out.print("请输入家庭成员ID: ");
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

            FamilyMember member = familyMemberDao.getFamilyMemberById(id);
            if (member == null) {
                System.out.println("未找到该家庭成员！");
                return;
            }

            System.out.println("\n========== 家庭成员详细信息 ==========");
            System.out.println("成员ID: " + member.getId());
            System.out.println("所属户头: " + (member.getHouseholderName() != null ? member.getHouseholderName() : "未知"));
            System.out.println("姓名: " + member.getName());
            System.out.println("身份证号: " + member.getIdCard());
            System.out.println("性别: " + member.getGender());
            System.out.println("与户主关系: " + member.getRelationToHouseholder());
            System.out.println("家庭住址: " + (member.getAddress() != null ? member.getAddress() : "无"));
            System.out.println("联系电话: " + (member.getPhone() != null ? member.getPhone() : "无"));
            System.out.println("工作单位: " + (member.getWorkUnit() != null ? member.getWorkUnit() : "无"));
            System.out.println("创建时间: " + member.getCreatedTime());
            System.out.println("=====================================");
        } catch (SQLException e) {
            System.out.println("数据库错误: " + e.getMessage());
        }
    }

    // 获取家庭成员详情（Panel调用版本）
    public FamilyMember getFamilyMemberById(int id) throws SQLException {
        if (id <= 0) {
            throw new IllegalArgumentException("ID必须大于0");
        }

        return familyMemberDao.getFamilyMemberById(id);
    }

    // 修改家庭成员（命令行版本）
    public void updateFamilyMember() {
        System.out.println("\n=== 修改家庭成员 ===");
        showAllFamilyMembers();

        try {
            System.out.print("请输入要修改的家庭成员ID: ");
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

            FamilyMember member = familyMemberDao.getFamilyMemberById(id);
            if (member == null) {
                System.out.println("未找到该家庭成员！");
                return;
            }

            System.out.println("当前信息:");
            System.out.println("姓名: " + member.getName());
            System.out.println("身份证号: " + member.getIdCard());
            System.out.println("性别: " + member.getGender());
            System.out.println("与户主关系: " + member.getRelationToHouseholder());
            System.out.println("联系电话: " + member.getPhone());
            System.out.println("工作单位: " + member.getWorkUnit());

            System.out.println("\n请输入新信息（直接回车保持原值）:");

            System.out.print("姓名[" + member.getName() + "]: ");
            String name = scanner.nextLine();
            if (ValidationUtil.isNotEmpty(name)) {
                member.setName(name);
            }

            System.out.print("身份证号[" + member.getIdCard() + "]: ");
            String idCard = scanner.nextLine();
            if (ValidationUtil.isNotEmpty(idCard)) {
                member.setIdCard(idCard);
            }

            System.out.print("性别[" + member.getGender() + "]: ");
            String gender = scanner.nextLine();
            if (ValidationUtil.isNotEmpty(gender)) {
                member.setGender(gender);
            }

            System.out.print("与户主关系[" + member.getRelationToHouseholder() + "]: ");
            String relation = scanner.nextLine();
            if (ValidationUtil.isNotEmpty(relation)) {
                member.setRelationToHouseholder(relation);
            }

            System.out.print("家庭住址[" + (member.getAddress() != null ? member.getAddress() : "") + "]: ");
            String address = scanner.nextLine();
            if (ValidationUtil.isNotEmpty(address)) {
                member.setAddress(address);
            }

            System.out.print("手机号[" + (member.getPhone() != null ? member.getPhone() : "") + "]: ");
            String phone = scanner.nextLine();
            if (ValidationUtil.isNotEmpty(phone)) {
                member.setPhone(phone);
            }

            System.out.print("工作单位[" + (member.getWorkUnit() != null ? member.getWorkUnit() : "") + "]: ");
            String workUnit = scanner.nextLine();
            if (ValidationUtil.isNotEmpty(workUnit)) {
                member.setWorkUnit(workUnit);
            }

            System.out.print("确认修改吗？(y/n): ");
            String confirm = scanner.nextLine();

            if ("y".equalsIgnoreCase(confirm)) {
                if (familyMemberDao.updateFamilyMember(member)) {
                    System.out.println("家庭成员修改成功！");
                } else {
                    System.out.println("家庭成员修改失败！");
                }
            } else {
                System.out.println("已取消修改操作。");
            }
        } catch (SQLException e) {
            System.out.println("数据库错误: " + e.getMessage());
        }
    }

    // 修改家庭成员（Panel调用版本）
    public boolean updateFamilyMember(FamilyMember member) throws SQLException {
        if (member == null) {
            throw new IllegalArgumentException("家庭成员信息不能为空");
        }

        if (member.getId() <= 0) {
            throw new IllegalArgumentException("ID必须大于0");
        }

        // 验证户头是否存在
        if (householdDao.getHouseholdById(member.getHouseholdId()) == null) {
            throw new IllegalArgumentException("户头不存在");
        }

        FamilyMember existingMember = familyMemberDao.getFamilyMemberById(member.getId());
        if (existingMember == null) {
            throw new IllegalArgumentException("未找到该家庭成员");
        }

        return familyMemberDao.updateFamilyMember(member);
    }

    // 搜索家庭成员（命令行版本）
    public void searchFamilyMembers() {
        System.out.println("\n=== 搜索家庭成员 ===");

        try {
            System.out.print("请输入搜索关键词（姓名或身份证号）: ");
            String keyword = scanner.nextLine();

            if (!ValidationUtil.isNotEmpty(keyword)) {
                System.out.println("错误：搜索关键词不能为空！");
                return;
            }

            List<FamilyMember> members = familyMemberDao.searchFamilyMembers(keyword);

            if (members.isEmpty()) {
                System.out.println("未找到匹配的家庭成员。");
                return;
            }

            System.out.println("\n找到 " + members.size() + " 个匹配的家庭成员:");
            System.out.println("ID\t姓名\t身份证号\t\t性别\t与户主关系\t联系电话");
            System.out.println("----------------------------------------------------------------");
            for (FamilyMember member : members) {
                System.out.printf("%d\t%s\t%s\t%s\t%s\t\t%s\n",
                        member.getId(), member.getName(),
                        member.getIdCard().length() > 10 ? member.getIdCard().substring(0, 10) + "..." : member.getIdCard(),
                        member.getGender(), member.getRelationToHouseholder(),
                        member.getPhone() != null ? member.getPhone() : "无");
            }
        } catch (SQLException e) {
            System.out.println("数据库错误: " + e.getMessage());
        }
    }

    // 搜索家庭成员（Panel调用版本）
    public List<FamilyMember> searchFamilyMembers(String keyword) throws SQLException {
        if (keyword == null || keyword.trim().isEmpty()) {
            throw new IllegalArgumentException("搜索关键词不能为空");
        }

        return familyMemberDao.searchFamilyMembers(keyword);
    }

    // 根据户头ID显示家庭成员（命令行版本）
    public void showFamilyMembersByHousehold() {
        System.out.println("\n=== 查看户头的家庭成员 ===");

        try {
            // 显示户头供选择
            System.out.println("现有户头:");
            HouseholdService householdService = new HouseholdService();
            householdService.showAllHouseholds();

            System.out.print("请输入户头ID: ");
            String householdIdStr = scanner.nextLine();

            if (!ValidationUtil.isNotEmpty(householdIdStr)) {
                System.out.println("错误：户头ID不能为空！");
                return;
            }

            int householdId;
            try {
                householdId = Integer.parseInt(householdIdStr);
            } catch (NumberFormatException e) {
                System.out.println("错误：请输入有效的户头ID！");
                return;
            }

            List<FamilyMember> members = familyMemberDao.getFamilyMembersByHouseholdId(householdId);

            if (members.isEmpty()) {
                System.out.println("该户头暂无家庭成员数据。");
                return;
            }

            System.out.println("\n家庭成员列表:");
            System.out.println("ID\t姓名\t身份证号\t\t性别\t与户主关系\t联系电话\t\t工作单位");
            System.out.println("-------------------------------------------------------------------------------------------------");
            for (FamilyMember member : members) {
                System.out.printf("%d\t%s\t%s\t%s\t%s\t\t%s\t%s\n",
                        member.getId(), member.getName(),
                        member.getIdCard().length() > 10 ? member.getIdCard().substring(0, 10) + "..." : member.getIdCard(),
                        member.getGender(), member.getRelationToHouseholder(),
                        member.getPhone() != null ? member.getPhone() : "无",
                        member.getWorkUnit() != null ? member.getWorkUnit() : "无");
            }

            System.out.println("总计: " + members.size() + " 个家庭成员");
        } catch (SQLException e) {
            System.out.println("数据库错误: " + e.getMessage());
        }
    }

    // 根据户头ID获取家庭成员（Panel调用版本）
    public List<FamilyMember> getFamilyMembersByHousehold(int householdId) throws SQLException {
        if (householdId <= 0) {
            throw new IllegalArgumentException("户头ID必须大于0");
        }

        // 验证户头是否存在
        if (householdDao.getHouseholdById(householdId) == null) {
            throw new IllegalArgumentException("户头不存在");
        }

        return familyMemberDao.getFamilyMembersByHouseholdId(householdId);
    }

    // 获取家庭成员统计信息
    public void showStatistics() {
        System.out.println("\n=== 家庭成员统计信息 ===");

        try {
            int total = familyMemberDao.getFamilyMemberCount();
            System.out.println("总家庭成员数: " + total);
        } catch (SQLException e) {
            System.out.println("数据库错误: " + e.getMessage());
        }
    }

    public List<FamilyMember> getFamilyMembersByHouseholdId(int householdId) {

        try {
            return familyMemberDao.getFamilyMembersByHouseholdId(householdId);
        } catch (SQLException e) {
            System.out.println("数据库错误: " + e.getMessage());
            return null;
        }
    }
}