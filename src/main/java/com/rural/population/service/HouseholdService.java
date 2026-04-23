// HouseholdService.java
package com.rural.population.service;

import com.rural.population.dao.HouseholdDao;
import com.rural.population.entity.Household;
import com.rural.population.util.ValidationUtil;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class HouseholdService {
    private HouseholdDao householdDao = new HouseholdDao();
    private PovertyTypeService povertyTypeService = new PovertyTypeService();
    private RegionService regionService = new RegionService();
    private Scanner scanner = new Scanner(System.in);

    // 增加户头
    public void addHousehold(int operatorId) {
        System.out.println("\n=== 增加户头 ===");

        try {
            System.out.print("户主姓名: ");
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
            if (householdDao.existsIdCard(idCard)) {
                System.out.println("错误：该身份证号已存在！");
                return;
            }

            System.out.print("性别(男/女): ");
            String gender = scanner.nextLine();

            if (!ValidationUtil.isValidGender(gender)) {
                System.out.println("错误：性别必须是'男'或'女'！");
                return;
            }

            System.out.print("家庭住址: ");
            String address = scanner.nextLine();

            if (!ValidationUtil.isNotEmpty(address)) {
                System.out.println("错误：家庭住址不能为空！");
                return;
            }

            System.out.print("宅基地面积(平方米): ");
            String areaStr = scanner.nextLine();

            if (!ValidationUtil.isValidPositiveNumber(areaStr)) {
                System.out.println("错误：请输入有效的正数！");
                return;
            }

            double area = Double.parseDouble(areaStr);

            System.out.print("手机号: ");
            String phone = scanner.nextLine();

            if (!ValidationUtil.isValidPhone(phone)) {
                System.out.println("错误：请输入有效的手机号！");
                return;
            }

            System.out.print("家庭人口: ");
            String sizeStr = scanner.nextLine();

            if (!ValidationUtil.isValidIntegerInRange(sizeStr, 1, 50)) {
                System.out.println("错误：请输入有效的家庭人口数(1-50)！");
                return;
            }

            int familySize = Integer.parseInt(sizeStr);

            // 显示贫困种类供选择
            System.out.println("\n可选的贫困种类:");
            povertyTypeService.showAllPovertyTypes();
            System.out.print("贫困种类ID: ");
            String povertyTypeIdStr = scanner.nextLine();

            int povertyTypeId;
            try {
                povertyTypeId = Integer.parseInt(povertyTypeIdStr);
            } catch (NumberFormatException e) {
                System.out.println("错误：请输入有效的贫困种类ID！");
                return;
            }

            // 显示地区供选择
            System.out.println("\n可选的地区:");
            regionService.showAllRegions();
            System.out.print("地区ID: ");
            String regionIdStr = scanner.nextLine();

            int regionId;
            try {
                regionId = Integer.parseInt(regionIdStr);
            } catch (NumberFormatException e) {
                System.out.println("错误：请输入有效的地区ID！");
                return;
            }

            System.out.print("确认添加吗？(y/n): ");
            String confirm = scanner.nextLine();

            if ("y".equalsIgnoreCase(confirm)) {
                Household household = new Household(name, idCard, gender, address,
                        area, phone, familySize,
                        povertyTypeId, regionId, operatorId);

                if (householdDao.addHousehold(household)) {
                    System.out.println("户头添加成功！");
                } else {
                    System.out.println("户头添加失败！");
                }
            } else {
                System.out.println("已取消添加操作。");
            }
        } catch (SQLException e) {
            System.out.println("数据库错误: " + e.getMessage());
        }
    }

    // 删除户头
    public void deleteHousehold() {
        System.out.println("\n=== 删除户头 ===");
        showAllHouseholds();

        try {
            System.out.print("请输入要删除的户头ID: ");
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

            System.out.print("确认删除吗？此操作将删除该户头的所有家庭成员！(y/n): ");
            String confirm = scanner.nextLine();

            if ("y".equalsIgnoreCase(confirm)) {
                if (householdDao.deleteHousehold(id)) {
                    System.out.println("户头删除成功！");
                } else {
                    System.out.println("户头删除失败！");
                }
            } else {
                System.out.println("已取消删除操作。");
            }
        } catch (SQLException e) {
            System.out.println("错误: " + e.getMessage());
        }
    }

    // 显示所有户头
    public void showAllHouseholds() {
        System.out.println("\n=== 所有户头信息 ===");

        try {
            List<Household> households = householdDao.getAllHouseholds();

            if (households.isEmpty()) {
                System.out.println("暂无户头信息。");
                return;
            }

            System.out.println("ID\t户主姓名\t身份证号\t\t性别\t家庭人口\t联系电话\t\t贫困类型");
            System.out.println("-----------------------------------------------------------------------------------------");
            for (Household h : households) {
                System.out.printf("%d\t%s\t%s\t%s\t%d\t%s\t%s\n",
                        h.getId(), h.getHouseholderName(),
                        h.getIdCard().length() > 10 ? h.getIdCard().substring(0, 10) + "..." : h.getIdCard(),
                        h.getGender(), h.getFamilySize(), h.getPhone(),
                        h.getPovertyTypeName() != null ? h.getPovertyTypeName() : "未知");
            }

            System.out.println("总计: " + households.size() + " 个户头");
        } catch (SQLException e) {
            System.out.println("数据库错误: " + e.getMessage());
        }
    }

    // 显示详细户头信息
    public void showHouseholdDetails() {
        System.out.println("\n=== 查看户头详情 ===");

        try {
            System.out.print("请输入户头ID: ");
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

            Household household = householdDao.getHouseholdById(id);
            if (household == null) {
                System.out.println("未找到该户头！");
                return;
            }

            System.out.println("\n========== 户头详细信息 ==========");
            System.out.println("户头ID: " + household.getId());
            System.out.println("户主姓名: " + household.getHouseholderName());
            System.out.println("身份证号: " + household.getIdCard());
            System.out.println("性别: " + household.getGender());
            System.out.println("家庭住址: " + household.getAddress());
            System.out.println("宅基地面积: " + household.getHouseArea() + " 平方米");
            System.out.println("联系电话: " + household.getPhone());
            System.out.println("家庭人口: " + household.getFamilySize());
            System.out.println("贫困类型: " + (household.getPovertyTypeName() != null ? household.getPovertyTypeName() : "未知"));
            System.out.println("所属地区: " + (household.getRegionName() != null ? household.getRegionName() : "未知"));
            System.out.println("录入操作员: " + (household.getOperatorName() != null ? household.getOperatorName() : "未知"));
            System.out.println("创建时间: " + household.getCreatedTime());
            System.out.println("===================================");
        } catch (SQLException e) {
            System.out.println("数据库错误: " + e.getMessage());
        }
    }

    // 修改户头
    public void updateHousehold() {
        System.out.println("\n=== 修改户头 ===");
        showAllHouseholds();

        try {
            System.out.print("请输入要修改的户头ID: ");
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

            Household household = householdDao.getHouseholdById(id);
            if (household == null) {
                System.out.println("未找到该户头！");
                return;
            }

            System.out.println("当前信息:");
            System.out.println("户主姓名: " + household.getHouseholderName());
            System.out.println("身份证号: " + household.getIdCard());
            System.out.println("性别: " + household.getGender());
            System.out.println("住址: " + household.getAddress());
            System.out.println("宅基地面积: " + household.getHouseArea());
            System.out.println("联系电话: " + household.getPhone());
            System.out.println("家庭人口: " + household.getFamilySize());

            System.out.println("\n请输入新信息（直接回车保持原值）:");

            System.out.print("户主姓名[" + household.getHouseholderName() + "]: ");
            String name = scanner.nextLine();
            if (ValidationUtil.isNotEmpty(name)) {
                household.setHouseholderName(name);
            }

            System.out.print("身份证号[" + household.getIdCard() + "]: ");
            String idCard = scanner.nextLine();
            if (ValidationUtil.isNotEmpty(idCard)) {
                household.setIdCard(idCard);
            }

            System.out.print("性别[" + household.getGender() + "]: ");
            String gender = scanner.nextLine();
            if (ValidationUtil.isNotEmpty(gender)) {
                household.setGender(gender);
            }

            System.out.print("家庭住址[" + household.getAddress() + "]: ");
            String address = scanner.nextLine();
            if (ValidationUtil.isNotEmpty(address)) {
                household.setAddress(address);
            }

            System.out.print("宅基地面积[" + household.getHouseArea() + "]: ");
            String areaStr = scanner.nextLine();
            if (ValidationUtil.isNotEmpty(areaStr)) {
                try {
                    double area = Double.parseDouble(areaStr);
                    household.setHouseArea(area);
                } catch (NumberFormatException e) {
                    System.out.println("错误：请输入有效的数字！");
                    return;
                }
            }

            System.out.print("手机号[" + household.getPhone() + "]: ");
            String phone = scanner.nextLine();
            if (ValidationUtil.isNotEmpty(phone)) {
                household.setPhone(phone);
            }

            System.out.print("家庭人口[" + household.getFamilySize() + "]: ");
            String sizeStr = scanner.nextLine();
            if (ValidationUtil.isNotEmpty(sizeStr)) {
                try {
                    int size = Integer.parseInt(sizeStr);
                    household.setFamilySize(size);
                } catch (NumberFormatException e) {
                    System.out.println("错误：请输入有效的整数！");
                    return;
                }
            }

            // 显示贫困种类供选择
            System.out.println("\n可选的贫困种类:");
            povertyTypeService.showAllPovertyTypes();
            System.out.print("贫困种类ID[" + household.getPovertyTypeId() + "]: ");
            String povertyTypeIdStr = scanner.nextLine();
            if (ValidationUtil.isNotEmpty(povertyTypeIdStr)) {
                try {
                    int povertyTypeId = Integer.parseInt(povertyTypeIdStr);
                    household.setPovertyTypeId(povertyTypeId);
                } catch (NumberFormatException e) {
                    System.out.println("错误：请输入有效的贫困种类ID！");
                    return;
                }
            }

            // 显示地区供选择
            System.out.println("\n可选的地区:");
            regionService.showAllRegions();
            System.out.print("地区ID[" + household.getRegionId() + "]: ");
            String regionIdStr = scanner.nextLine();
            if (ValidationUtil.isNotEmpty(regionIdStr)) {
                try {
                    int regionId = Integer.parseInt(regionIdStr);
                    household.setRegionId(regionId);
                } catch (NumberFormatException e) {
                    System.out.println("错误：请输入有效的地区ID！");
                    return;
                }
            }

            System.out.print("确认修改吗？(y/n): ");
            String confirm = scanner.nextLine();

            if ("y".equalsIgnoreCase(confirm)) {
                if (householdDao.updateHousehold(household)) {
                    System.out.println("户头修改成功！");
                } else {
                    System.out.println("户头修改失败！");
                }
            } else {
                System.out.println("已取消修改操作。");
            }
        } catch (SQLException e) {
            System.out.println("数据库错误: " + e.getMessage());
        }
    }

    // 搜索户头
    public void searchHouseholds() {
        System.out.println("\n=== 搜索户头 ===");

        try {
            System.out.print("请输入搜索关键词（户主姓名或身份证号）: ");
            String keyword = scanner.nextLine();

            if (!ValidationUtil.isNotEmpty(keyword)) {
                System.out.println("错误：搜索关键词不能为空！");
                return;
            }

            List<Household> households = householdDao.searchHouseholds(keyword);

            if (households.isEmpty()) {
                System.out.println("未找到匹配的户头。");
                return;
            }

            System.out.println("\n找到 " + households.size() + " 个匹配的户头:");
            System.out.println("ID\t户主姓名\t身份证号\t\t性别\t家庭人口\t联系电话");
            System.out.println("----------------------------------------------------------------");
            for (Household h : households) {
                System.out.printf("%d\t%s\t%s\t%s\t%d\t%s\n",
                        h.getId(), h.getHouseholderName(),
                        h.getIdCard().length() > 10 ? h.getIdCard().substring(0, 10) + "..." : h.getIdCard(),
                        h.getGender(), h.getFamilySize(), h.getPhone());
            }
        } catch (SQLException e) {
            System.out.println("数据库错误: " + e.getMessage());
        }
    }

    // 获取户头统计信息
    public void showStatistics() {
        System.out.println("\n=== 户头统计信息 ===");

        try {
            int total = householdDao.getHouseholdCount();
            System.out.println("总户头数: " + total);

            List<Object[]> statistics = householdDao.getPovertyStatistics();
            if (!statistics.isEmpty()) {
                System.out.println("\n贫困类型统计:");
                System.out.println("贫困类型\t\t户数");
                System.out.println("----------------------");
                for (Object[] stat : statistics) {
                    System.out.printf("%s\t\t%d\n", stat[0], stat[1]);
                }
            }
        } catch (SQLException e) {
            System.out.println("数据库错误: " + e.getMessage());
        }
    }

    // 根据操作员ID获取户头列表
    public List<Household> getHouseholdsByOperatorId(int operatorId) throws SQLException {
        return householdDao.getHouseholdsByOperatorId(operatorId);
    }

    // ====== 添加HouseholdPanel调用的方法 ======

    // 获取所有户头
    public List<Household> getAllHouseholds() throws SQLException {
        return householdDao.getAllHouseholds();
    }

    // 搜索户头（带参数）
    public List<Household> searchHouseholds(String keyword) throws SQLException {
        return householdDao.searchHouseholds(keyword);
    }

    // 根据ID获取户头
    public Household getHouseholdById(int id) throws SQLException {
        return householdDao.getHouseholdById(id);
    }

    // 删除户头（带参数）
    public boolean deleteHousehold(int id) throws SQLException {
        return householdDao.deleteHousehold(id);
    }
}