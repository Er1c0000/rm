import request from '@/utils/request'

// 查询抽签结果列表
export function listResult(query) {
  return request({
    url: '/chouqian/result/list',
    method: 'get',
    params: query
  })
}

// 查询抽签结果详细
export function getResult(id) {
  return request({
    url: '/chouqian/result/' + id,
    method: 'get'
  })
}

// 新增抽签结果
export function addResult(data) {
  return request({
    url: '/chouqian/result',
    method: 'post',
    data: data
  })
}

// 修改抽签结果
export function updateResult(data) {
  return request({
    url: '/chouqian/result',
    method: 'put',
    data: data
  })
}

// 删除抽签结果
export function delResult(id) {
  return request({
    url: '/chouqian/result/' + id,
    method: 'delete'
  })
}
