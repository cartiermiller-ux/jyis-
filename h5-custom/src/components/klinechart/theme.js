const textColorDark = '#939393'//右侧Y轴刻度
const gridColorDark = '#242424'
const axisLineColorDark = '#242424'
const crossTextBackgroundColorDark = '#000000'

const textColorLight = '#ededed'
const gridColorLight = '#000000'
const axisLineColorLight = '#ededed'
const crossTextBackgroundColorLight = '#000000'

export default function(theme) {
	const textColor = theme === 'dark' ? textColorDark : textColorLight
	const gridColor = theme === 'dark' ? gridColorDark : gridColorLight
	const axisLineColor = theme === 'dark' ? axisLineColorDark : axisLineColorLight
	const crossLineColor = theme === 'dark' ? axisLineColorDark : axisLineColorLight
	const crossTextBackgroundColor = theme === 'dark' ? crossTextBackgroundColorDark : crossTextBackgroundColorLight
	return {
		grid: {
			horizontal: {
				color: gridColor
			},
			vertical: {
				color: gridColor
			}
		},
		candle: {
			bar: {
				// upColor: '#EF5350',
				// downColor: '#26A69A',
				noChangeColor: '#888888'
			},
			priceMark: {
				high: {
					color: textColor
				},
				low: {
					color: textColor
				}
			},
			tooltip: {
				showRule:'none',
				labels: ['Time', 'Open', 'Close', 'High', 'Low'],
				text: {
					color: textColor
				},
				showType:'standard',
				rect:{
					offsetTop: 24,
					borderColor: '#ededed',
					backgroundColor: '#ededed'
				}
			}
		},
		technicalIndicator: {
			tooltip: {
				showParams: false,
			}
		},
		xAxis: {
			axisLine: {
				color: axisLineColor
			},
			tickLine: {
				color: axisLineColor
			},
			tickText: {
				color: textColor
			}
		},
		yAxis: {
			axisLine: {
				color: axisLineColor
			},
			tickLine: {
				color: axisLineColor
			},
			tickText: {
				color: textColor
			}
		},
		separator: {
			color: axisLineColor
		},
		crosshair: {

			horizontal: {
				line: {
					color: crossLineColor
				},
				text: {
					backgroundColor: crossTextBackgroundColor
				}
			},
			vertical: {
				line: {
					color: crossLineColor
				},
				text: {
					backgroundColor: crossTextBackgroundColor
				}
			}
		}
	}
}
