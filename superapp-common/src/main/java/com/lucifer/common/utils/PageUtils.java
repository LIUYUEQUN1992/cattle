package com.lucifer.common.utils;

import com.github.pagehelper.PageHelper;
import com.lucifer.common.core.page.PageDomain;
import com.lucifer.common.core.page.TableSupport;
import com.lucifer.common.utils.sql.SqlUtil;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

/**
 * 分页工具类
 *
 * @author lucifer
 */
public class PageUtils extends PageHelper {
    /**
     * 设置请求分页数据
     */
    public static void startPage() {
        PageDomain pageDomain = TableSupport.buildPageRequest();
        Integer pageNum = pageDomain.getPageNum();
        Integer pageSize = pageDomain.getPageSize();
        String orderBy = SqlUtil.escapeOrderBySql(pageDomain.getOrderBy());
        Boolean reasonable = pageDomain.getReasonable();
        PageHelper.startPage(pageNum, pageSize, orderBy).setReasonable(reasonable);
    }

    public static PageRequest startPagePlus() {
        PageDomain pageDomain = TableSupport.buildPageRequest();
        Integer pageNum = pageDomain.getPageNum();
        Integer pageSize = pageDomain.getPageSize();
        String orderByColumn = pageDomain.getOrderByColumn();
        String isAsc = pageDomain.getIsAsc();
        if (StringUtils.isNotEmpty(orderByColumn)) {
            orderByColumn = StringUtils.toUnderScoreCase(orderByColumn);
            Sort sort = Sort.by(Sort.Direction.DESC, orderByColumn);
            if ("asc".equals(isAsc)) {
                sort = Sort.by(Sort.Direction.ASC, orderByColumn);
            }
            return PageRequest.of(pageNum - 1, pageSize, sort);
        }
        return PageRequest.of(pageNum - 1, pageSize);
    }

    /**
     * 清理分页的线程变量
     */
    public static void clearPage() {
        PageHelper.clearPage();
    }
}
