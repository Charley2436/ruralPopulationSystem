// RegionService.java
package com.rural.population.service;

import com.rural.population.dao.RegionDao;
import com.rural.population.entity.Region;
import com.rural.population.util.ValidationUtil;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class RegionService {
    private RegionDao regionDao = new RegionDao();
    private Scanner scanner = new Scanner(System.in);

    // 增加地区
    public void addRegion() {
        System.out.println("\n=== 增加地区 ===");

        try {
            // 显示现有地区以供选择父地区
            System.out.println("现有地区：");
            showAllRegions();

            System.out.print("地区编码: ");
            String regionCode = scanner.nextLine();

            if (!ValidationUtil.isNotEmpty(regionCode)) {
                System.out.println("错误：地区编码不能为空！");
                return;
            }

            // 检查地区编码是否存在
            if (regionDao.existsRegionCode(regionCode)) {
                System.out.println("错误：该地区编码已存在！");
                return;
            }

            System.out.print("地区名称: ");
            String regionName = scanner.nextLine();

            if (!ValidationUtil.isNotEmpty(regionName)) {
                System.out.println("错误：地区名称不能为空！");
                return;
            }

            System.out.print("地区类型 (1:省, 2:市, 3:县, 4:乡, 5:村): ");
            String typeStr = scanner.nextLine();

            if (!ValidationUtil.isValidIntegerInRange(typeStr, 1, 5)) {
                System.out.println("错误：请输入有效的地区类型(1-5)！");
                return;
            }

            int regionType = Integer.parseInt(typeStr);

            Integer parentId = null;
            if (regionType > 1) {
                System.out.print("父地区ID (输入0表示无父地区): ");
                String parentIdStr = scanner.nextLine();

                if (ValidationUtil.isNotEmpty(parentIdStr)) {
                    try {
                        parentId = Integer.parseInt(parentIdStr);
                        if (parentId == 0) {
                            parentId = null;
                        } else {
                            // 验证父地区是否存在
                            Region parentRegion = regionDao.getRegionById(parentId);
                            if (parentRegion == null) {
                                System.out.println("错误：父地区不存在！");
                                return;
                            }
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("错误：请输入有效的父地区ID！");
                        return;
                    }
                }
            }

            System.out.print("确认添加吗？(y/n): ");
            String confirm = scanner.nextLine();

            if ("y".equalsIgnoreCase(confirm)) {
                Region region = new Region(regionCode, regionName, regionType, parentId);

                if (regionDao.addRegion(region)) {
                    System.out.println("地区添加成功！");
                } else {
                    System.out.println("地区添加失败！");
                }
            } else {
                System.out.println("已取消添加操作。");
            }
        } catch (SQLException e) {
            System.out.println("数据库错误: " + e.getMessage());
        }
    }

    // 删除地区
    public void deleteRegion() {
        System.out.println("\n=== 删除地区 ===");
        showAllRegions();

        try {
            System.out.print("请输入要删除的地区ID: ");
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
                if (regionDao.deleteRegion(id)) {
                    System.out.println("地区删除成功！");
                } else {
                    System.out.println("地区删除失败！");
                }
            } else {
                System.out.println("已取消删除操作。");
            }
        } catch (SQLException e) {
            System.out.println("错误: " + e.getMessage());
        }
    }

    // 显示所有地区
    public List<Region> showAllRegions() {
        System.out.println("\n=== 所有地区 ===");

        try {
            List<Region> list = regionDao.getAllRegions();

            if (list.isEmpty()) {
                System.out.println("暂无地区数据。");
                return list;
            }

            System.out.println("ID\t编码\t\t名称\t\t类型\t父ID");
            System.out.println("--------------------------------------------------------------");
            for (Region region : list) {
                System.out.printf("%d\t%s\t%s\t%s\t%s\n",
                        region.getId(), region.getRegionCode(),
                        region.getRegionName(), region.getRegionTypeName(),
                        region.getParentId() != null ? region.getParentId() : "无");
            }

            System.out.println("总计: " + list.size() + " 个地区");
        } catch (SQLException e) {
            System.out.println("数据库错误: " + e.getMessage());
        }
        return null;
    }
    public List<Region> getAllRegions() throws SQLException {
        return regionDao.getAllRegions(); // 假设DAO已实现该方法
    }

    // 修改地区
    public void updateRegion() {
        System.out.println("\n=== 修改地区 ===");
        showAllRegions();

        try {
            System.out.print("请输入要修改的地区ID: ");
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

            Region region = regionDao.getRegionById(id);
            if (region == null) {
                System.out.println("错误：未找到该地区！");
                return;
            }

            System.out.println("当前信息:");
            System.out.println("编码: " + region.getRegionCode());
            System.out.println("名称: " + region.getRegionName());
            System.out.println("类型: " + region.getRegionTypeName());

            System.out.println("\n请输入新信息（直接回车保持原值）:");

            System.out.print("编码[" + region.getRegionCode() + "]: ");
            String regionCode = scanner.nextLine();
            if (ValidationUtil.isNotEmpty(regionCode)) {
                region.setRegionCode(regionCode);
            }

            System.out.print("名称[" + region.getRegionName() + "]: ");
            String regionName = scanner.nextLine();
            if (ValidationUtil.isNotEmpty(regionName)) {
                region.setRegionName(regionName);
            }

            System.out.print("确认修改吗？(y/n): ");
            String confirm = scanner.nextLine();

            if ("y".equalsIgnoreCase(confirm)) {
                if (regionDao.updateRegion(region)) {
                    System.out.println("地区修改成功！");
                } else {
                    System.out.println("地区修改失败！");
                }
            } else {
                System.out.println("已取消修改操作。");
            }
        } catch (SQLException e) {
            System.out.println("数据库错误: " + e.getMessage());
        }
    }

    // 显示地区树状结构
    public void showRegionTree() {
        System.out.println("\n=== 地区树状结构 ===");

        try {
            List<Region> regionTree = regionDao.getRegionTree();

            if (regionTree.isEmpty()) {
                System.out.println("暂无地区数据。");
                return;
            }

            displayRegionTree(regionTree, 0);
        } catch (SQLException e) {
            System.out.println("数据库错误: " + e.getMessage());
        }
    }

    // 递归显示地区树
    private void displayRegionTree(List<Region> regions, int level) {
        String indent = "";
        for (int i = 0; i < level; i++) {
            indent += "  ";
        }

        for (Region region : regions) {
            System.out.println(indent + region);
            if (!region.getChildren().isEmpty()) {
                displayRegionTree(region.getChildren(), level + 1);
            }
        }
    }

    // 获取地区列表（供其他Service使用）
    public List<Region> getRegionList() throws SQLException {
        return regionDao.getAllRegions();
    }

    // 获取地区树（供其他Service使用）
    public List<Region> getRegionTreeList() throws SQLException {
        return regionDao.getRegionTree();
    }

    public Region getRegionById(int id) {
            return null;
    }

    public boolean addRegion(Region region) {
            return false;
    }

    public boolean updateRegion(Region region) {
            return false;
    }

    public boolean deleteRegion(int id) {
            return false;
    }
}