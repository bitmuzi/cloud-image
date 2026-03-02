package org.example.cloudimagebackend.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import org.example.cloudimagebackend.model.dto.space.SpaceAddRequest;
import org.example.cloudimagebackend.model.dto.space.SpaceQueryRequest;
import org.example.cloudimagebackend.model.entity.Space;
import org.example.cloudimagebackend.model.entity.User;
import org.example.cloudimagebackend.model.vo.SpaceVO;

import javax.servlet.http.HttpServletRequest;

/**
* @author hp-pc
* @description 针对表【space(空间)】的数据库操作Service
* @createDate 2026-01-20 12:05:17
*/
public interface SpaceService extends IService<Space> {

    /**
     * 创建空间
     *
     * @param spaceAddRequest
     * @param loginUser
     * @return
     */
    long addSpace(SpaceAddRequest spaceAddRequest, User loginUser);

    /**
     * 校验空间
     *
     * @param space
     */
    void validSpace(Space space, boolean add);

    /**
     * 获取查询对象
     *
     * @param spaceQueryRequest
     * @return
     */
    QueryWrapper<Space> getQueryWrapper(SpaceQueryRequest spaceQueryRequest);

    /**
     * 获取空间包装类(单条)
     *
     * @param space
     * @param request
     * @return
     */
    SpaceVO getSpaceVO(Space space, HttpServletRequest request);

    /**
     * 获取空间包装类(分页)
     *
     * @param spacePage
     * @param request
     * @return
     */
    Page<SpaceVO> getSpaceVOPage(Page<Space> spacePage, HttpServletRequest request);

    /**
     * 根据空间级别填充空间信息
     *
     * @param space
     */
    void fillSpaceBySpaceLevel(Space space);
}
