import request from '@/utils/request'

// 查询评审人员列表
export function listReviewer(query) {
  return request({
    url: '/chouqian/reviewer/list',
    method: 'get',
    params: query
  })
}

// 查询评审人员详细
export function getReviewer(id) {
  return request({
    url: '/chouqian/reviewer/' + id,
    method: 'get'
  })
}

// 新增评审人员
export function addReviewer(data) {
  return request({
    url: '/chouqian/reviewer',
    method: 'post',
    data: data
  })
}

// 修改评审人员
export function updateReviewer(data) {
  return request({
    url: '/chouqian/reviewer',
    method: 'put',
    data: data
  })
}

// 删除评审人员
export function delReviewer(id) {
  return request({
    url: '/chouqian/reviewer/' + id,
    method: 'delete'
  })
}
