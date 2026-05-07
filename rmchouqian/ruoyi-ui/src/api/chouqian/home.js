import request from '@/utils/request'

// 抽签
export function draw(data) {
  return request({
    url: '/chouqian/home/draw',
    method: 'post',
    params: data
  })
}

// 补抽
export function supplement(data) {
  return request({
    url: '/chouqian/home/supplement',
    method: 'post',
    params: data
  })
}
