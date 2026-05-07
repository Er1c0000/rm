import request from '@/utils/request'

// 查询抽签项目列表
export function listProject(query) {
  return request({
    url: '/chouqian/project/list',
    method: 'get',
    params: query
  })
}

// 查询抽签项目详细
export function getProject(id) {
  return request({
    url: '/chouqian/project/' + id,
    method: 'get'
  })
}

// 新增抽签项目
export function addProject(data) {
  return request({
    url: '/chouqian/project',
    method: 'post',
    data: data
  })
}

// 修改抽签项目
export function updateProject(data) {
  return request({
    url: '/chouqian/project',
    method: 'put',
    data: data
  })
}

// 删除抽签项目
export function delProject(id) {
  return request({
    url: '/chouqian/project/' + id,
    method: 'delete'
  })
}
