import request from '@/utils/request'

// 查询专家人员列表
export function listExpert(query) {
  return request({
    url: '/chouqian/expert/list',
    method: 'get',
    params: query
  })
}

// 查询专家人员详细
export function getExpert(id) {
  return request({
    url: '/chouqian/expert/' + id,
    method: 'get'
  })
}

// 新增专家人员
export function addExpert(data) {
  return request({
    url: '/chouqian/expert',
    method: 'post',
    data: data
  })
}

// 修改专家人员
export function updateExpert(data) {
  return request({
    url: '/chouqian/expert',
    method: 'put',
    data: data
  })
}

// 删除专家人员
export function delExpert(id) {
  return request({
    url: '/chouqian/expert/' + id,
    method: 'delete'
  })
}
