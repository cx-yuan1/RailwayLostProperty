package com.station.lostfound.interceptor;

import com.station.lostfound.common.Constants;
import com.station.lostfound.entity.User;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * 角色权限拦截器
 * 根据用户角色限制访问不同的URL路径
 */
public class RoleInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute(Constants.SESSION_USER);
        
        // 未登录直接放行（由LoginInterceptor处理）
        if (user == null) {
            return true;
        }
        
        String uri = request.getRequestURI();
        int role = user.getRole();
        
        // 管理员端路径检查
        if (uri.startsWith("/admin/") || uri.startsWith("/user/") || uri.startsWith("/statistics/")) {
            if (role != Constants.Role.ADMIN) {
                response.sendRedirect(request.getContextPath() + "/access-denied");
                return false;
            }
        }
        
        // 地点管理权限
        if (uri.startsWith("/location/")) {
            // 获取启用地点列表和分组统计：所有登录用户可访问
            if (uri.equals("/location/enabled") || uri.equals("/location/grouped-stats")) {
                return true;
            }
            // 地点管理（增删改查列表）：只有管理员可以
            if (role != Constants.Role.ADMIN) {
                response.sendRedirect(request.getContextPath() + "/access-denied");
                return false;
            }
        }
        
        // 公告权限：所有人可查看，只有管理员可增删改
        if (uri.startsWith("/notice/")) {
            // 查看列表和详情：所有角色都可以
            if (uri.equals("/notice/list") || uri.startsWith("/notice/detail")) {
                // 放行
            } else {
                // 增删改操作：只有管理员可以
                if (role != Constants.Role.ADMIN) {
                    response.sendRedirect(request.getContextPath() + "/access-denied");
                    return false;
                }
            }
        }
        
        // 工作人员端路径检查
        if (uri.startsWith("/staff/")) {
            if (role != Constants.Role.STAFF && role != Constants.Role.ADMIN) {
                response.sendRedirect(request.getContextPath() + "/access-denied");
                return false;
            }
        }
        
        // 业务功能路径权限控制
        if (uri.startsWith("/found/") || uri.startsWith("/claim/list") || uri.startsWith("/claim/detail")) {
            // 捡拾物品管理、认领审核：管理员和工作人员可访问
            if (role == Constants.Role.PASSENGER) {
                // 旅客只能访问认领相关的自己的记录
                if (!uri.startsWith("/claim/my") && !uri.startsWith("/claim/apply")) {
                    response.sendRedirect(request.getContextPath() + "/access-denied");
                    return false;
                }
            }
        }
        
        // 遗失申报路径权限控制
        if (uri.startsWith("/lost/")) {
            // 所有角色都可以查看遗失申报列表
            // 但旅客只能添加和查看自己的申报
            if (role == Constants.Role.PASSENGER) {
                if (uri.equals("/lost/list") || uri.startsWith("/lost/edit") || uri.startsWith("/lost/delete")) {
                    // 旅客不能访问全部列表和编辑删除功能
                    if (!uri.equals("/lost/my") && !uri.equals("/lost/add") && !uri.startsWith("/lost/detail")) {
                        response.sendRedirect(request.getContextPath() + "/access-denied");
                        return false;
                    }
                }
            }
        }
        
        return true;
    }
}
