/**
 * Created by jiachenpan on 16/11/18.
 */

export function parseTime(time: Date | string | number | null | undefined, cFormat?: string) {
  if (arguments.length === 0 || time === null || time === undefined) {
    return null
  }
  const format = cFormat || '{y}-{m}-{d} {h}:{i}:{s}'
  let date: Date
  if (typeof time === 'object') {
    date = time
  } else {
    if (('' + time).length === 10) time = parseInt(String(time)) * 1000
    date = new Date(time)
  }
  const formatObj: Record<string, number> = {
    y: date.getFullYear(),
    m: date.getMonth() + 1,
    d: date.getDate(),
    h: date.getHours(),
    i: date.getMinutes(),
    s: date.getSeconds(),
    a: date.getDay()
  }
  const time_str = format.replace(/{(y|m|d|h|i|s|a)+}/g, (result: string, key: string): string => {
    let value: string | number = formatObj[key]
    // Note: getDay() returns 0 on Sunday
    if (key === 'a') { return ['日', '一', '二', '三', '四', '五', '六'][value as number] }
    if (result.length > 0 && value < 10) {
      value = '0' + value
    }
    return String(value || 0)
  })
  return time_str
}

export function formatTime(time: string | number, option?: string) {
  const t = +time * 1000
  const d = new Date(t)
  const now = Date.now()

  const diff = (now - +d) / 1000

  if (diff < 30) {
    return '刚刚'
  } else if (diff < 3600) {
    // less 1 hour
    return Math.ceil(diff / 60) + '分钟前'
  } else if (diff < 3600 * 24) {
    return Math.ceil(diff / 3600) + '小时前'
  } else if (diff < 3600 * 24 * 2) {
    return '1天前'
  }
  if (option) {
    return parseTime(t, option)
  } else {
    return (
      d.getMonth() +
      1 +
      '月' +
      d.getDate() +
      '日' +
      d.getHours() +
      '时' +
      d.getMinutes() +
      '分'
    )
  }
}

export function isExternal(path?: string | null) {
  return /^(https?:|mailto:|tel:)/.test(path || '')
}
