/** 系统模块 */
$(function() {
	if ($(".areacode-select").length > 0) {
		// $.modal.loading("正在加载数据，请稍后...");
		$("#areacode").combotree({
			url : ctx + "base/area/getAreacode",
			textField : 'name',
			animate : true,
			checkbox : false,
			border : false,
			onlyLeafCheck : true,
			onLoadSuccess : function(node, result) {
				if (result.length > 0) {
					$("#areacode").prop("disabled",false);
					//只有一项且没有子项的时候，默认选中
					if (result.length==1 && null==result[0].children) {
						$("#areacode").combotree('setValue', result[0].id);
						// 触发input改变事件
						$("#areacode").trigger("change");
					}
				}
			},
			onClick : function(node) {
				//非父节点触发
				if($(this).tree('isLeaf', node.target)) {
					$("#areacode").val(node.id);
					// 触发input改变事件
					$("#areacode").trigger("change");
				}
			},
			/*onSelect : function(node) {
				*//**
			 *  当选中该节点时展开该节点，同时关闭其他节点    
			 *//*
				if (node.state == "closed") {
					$(this).tree('expand', node.target);
				} else {
					var isLeaf = $(this).tree('isLeaf', node.target);
					if (!isLeaf) {
						$(this).tree("collapse", node.target);
					}
				}
			},*/
			onBeforeSelect:function(node){ //禁止选择父节点
				if(!$(this).tree('isLeaf', node.target)) {
					return false;
				}
			}
		});
	}

	if ($(".areacode-select-f").length > 0) {
		$("#areacode").combotree({
			url : ctx + "core/inpayArea/getAreacode",
			textField : 'text',
			animate : true,
			checkbox : false,
			border : false,
			onlyLeafCheck : true,
			onLoadSuccess : function(node, result) {
				if (result.length > 0) {
					$("#areacode").prop("disabled",false);
					//只有一项且没有子项的时候，默认选中
					if (result.length==1 && null==result[0].children) {
						$("#areacode").combotree('setValue', result[0].id);
						// 触发input改变事件
						$("#areacode").trigger("change");
					}
				}
			},
			onClick : function(node) {
				$("#areacode").val(node.id);
				// 触发input改变事件
				$("#areacode").trigger("change");
			}/*,
                onBeforeSelect:function(node){ //禁止选择父节点
                    if(!$(this).tree('isLeaf', node.target)) {
                        return false;
                    }
                }*/
		});
	}

	if ($(".areacode-select-untriggle").length > 0) {
		// $.modal.loading("正在加载数据，请稍后...");
		$("#areacode").combotree({
			url: ctx + "base/area/getAreacode",
			textField: 'name',
			animate: true,
			checkbox: false,
			border: false,
			onlyLeafCheck: true,
			onLoadSuccess: function (node, result) {
				if (result.length > 0) {
					$("#areacode").prop("disabled", false);
					//只有一项且没有子项的时候，默认选中
					if (result.length == 1 && null == result[0].children) {
						$("#areacode").combotree('setValue', result[0].id);
					}
				}
			},
			onClick: function (node) {
				//非父节点触发
				if ($(this).tree('isLeaf', node.target)) {
					$("#areacode").val(node.id);
					// 触发input改变事件
					$("#areacode").trigger("change");
				}
			},
			onBeforeSelect: function (node) { //禁止选择父节点
				if (!$(this).tree('isLeaf', node.target)) {
					return false;
				}
			}
		});
	}

	if ($(".date-input").length > 0) {
		layui.use('laydate', function() {
			var laydate = layui.laydate;
			var times = $(".date-input");
			// 控制控件外观
			var type = times.attr("data-type") || 'date';
			// 控制回显格式
			var format = times.attr("data-format") || 'yyyyMMdd';
			var startDate = laydate.render({
				elem: '#startTime',
				theme: 'molv',
				trigger: 'click',
				type: type,
				format: format,
				done: function(value, date) {
					// 结束时间大于开始时间
					if (value !== '') {
						endDate.config.min.year = date.year;
						endDate.config.min.month = date.month - 1;
						endDate.config.min.date = date.date;
					} else {
						endDate.config.min.year = '';
						endDate.config.min.month = '';
						endDate.config.min.date = '';
					}
				}
			});

			var endDate = laydate.render({
				elem: '#endTime',
				min: 'new Date()',
				theme: 'molv',
				trigger: 'click',
				type: type,
				format: format,
				done: function(value, date) {
					// 开始时间小于结束时间
					if (value !== '') {
						startDate.config.max.year = date.year;
						startDate.config.max.month = date.month - 1;
						startDate.config.max.date = date.date;
					} else {
						startDate.config.max.year = '';
						startDate.config.max.month = '';
						startDate.config.max.date = '';
					}
				}
			});
		});
	}
});

/** ***自定义系统全局函数***** */

var initAreaid = function () {
	$("#areaid").combotree({
		url : ctx + "core/inpayArea/getAreacode",
		textField : 'text',
		animate : true,
		checkbox : false,
		border : false,
		onlyLeafCheck : true,
		onLoadSuccess : function(node, result) {
			if (result.length > 0) {
				$("#areaid").prop("disabled",false);
				//只有一项且没有子项的时候，默认选中
				if (result.length==1 && null==result[0].children) {
					$("#areaid").combotree('setValue', result[0].id);
					// 触发input改变事件
					$("#areaid").trigger("change");
				}
			}
		},
		onClick : function(node) {
			//非父节点触发
			if($(this).tree('isLeaf', node.target)) {
				$("#areaid").val(node.id);
				// 触发input改变事件
				$("#areaid").trigger("change");
			}
		},
		onBeforeSelect:function(node){ //禁止选择父节点
			if(!$(this).tree('isLeaf', node.target)) {
				return false;
			}
		}
	});
}

var initAreaSelectF = function (options, areacode) {
	$("#areacode").combotree({
		url: ctx + "base/area/getAreacode",
		textField: 'text',
		animate: true,
		checkbox: false,
		border: false,
		onClick: function (node) {
			$("#areacode").val(node.id);
			// 触发input改变事件
			$("#areacode").trigger("change");
		},
		onLoadSuccess: function (node, result) {
			if (result.length > 0) {
				$("#areacode").prop("disabled", false);
				if(undefined!=areacode && $.common.isNotEmpty(areacode)) {
					$("#areacode").combotree('setValue', areacode);
				}else {
					$("#areacode").combotree('setValue', result[0].id);
				}
				// 触发input改变事件
				$("#areacode").trigger("change");
				//如果传入了参数,则初始化表单
				if(options!=undefined) {
					$.table.init(options);
				}
			}
		},
		onSelect: function (node) {
			/**
			 *  当选中该节点时展开该节点，同时关闭其他节点    
			 */
			if (node.state == "closed") {
				$(this).tree('expand', node.target);
			}/* else {
					var isLeaf = $(this).tree('isLeaf', node.target);
					if (!isLeaf) {
						$(this).tree("collapse", node.target);
					}
				}*/
		}
	});
};

var initAreaUnselect = function () {
	$("#areacode").combotree({
		url : ctx + "base/area/getAreacode",
		textField : 'text',
		animate : true,
		checkbox : false,
		border : false,
		onClick : function(node) {
			$("#areacode").val(node.id);
			// 触发input改变事件
			$("#areacode").trigger("change");
		},
		onSelect : function(node) {
			if (node.state == "closed") {
				$(this).tree('expand', node.target);
			}
		}
	});
};

var initProjUnselect = function () {

	$("#projid").combotree({
		url : ctx + "/fee/proj/getUserProj",
		textField : 'name',
		animate : true,
		checkbox : false,
		border : false,
		onlyLeafCheck : true,
		onClick : function(node) {
			$("#projid").val(node.id);
			// 触发input改变事件
			$("#projid").trigger("change");
		},
		onSelect : function(node) {
			if (node.state == "closed") {
				$(this).tree('expand', node.target);
			}
		}
	});
};

var initProjUnselectChild = function (params) {
	$("#projid").combotree({
		url : ctx + "/fee/proj/getUserProjCondition",
		queryParams:params,
		textField : 'name',
		animate : true,
		checkbox : false,
		border : false,
		onlyLeafCheck : true,
		onLoadSuccess: function (node, result) {
			if (result.length > 0){
				//获取projid值
				var projid = $("#projid").val();
				if (undefined != projid && "" != projid && projid.length > 0){
					// 触发input改变事件
					$("#projid").trigger("change");
				}
			}
		},
		onBeforeSelect: function (node) { //禁止选择父节点
			if (!$(this).tree('isLeaf', node.target)) {
				return false;
			}
		},
		onClick : function(node) {
			//非父节点触发
			if($(this).tree('isLeaf', node.target)) {
				$("#projid").val(node.id);
				// 触发input改变事件
				$("#projid").trigger("change");
			}
		},
		onSelect : function(node) {
			if (node.state == "closed") {
				$(this).tree('expand', node.target);
			}
		}
	});
};

var initProjExFUnselect = function () {
	$("#projid").combotree({
		url : ctx + "/fee/proj/getUserProj",
		textField : 'name',
		animate : true,
		checkbox : false,
		border : false,
		onlyLeafCheck : true,
		onClick : function(node) {
			if($(this).tree('isLeaf', node.target)) {
				$("#projid").val(node.id);
				// 触发input改变事件
				$("#projid").trigger("change");
			}
		},
		onBeforeSelect:function(node){ //禁止选择父节点
			if(!$(this).tree('isLeaf', node.target)) {
				return false;
			}
		}
	});
};

/**
 * 修改信息 areacode-校区 id-编号
 */
var editDoubleId = function(areacode, id) {
	var url = table.options.updateUrl + "/" + areacode + "/" + id;
	$.modal.open("修改" + table.options.modalName, url);
};

/**
 * 删除信息 areacode-校区 id-编号
 */
var removeDoubleId = function(areacode, id) {
	var url = table.options.removeUrl;
	$.modal.confirm("确定删除该条" + table.options.modalName + "信息吗？", function() {
		var url = $.common.isEmpty(id) ? table.options.removeUrl
			: table.options.removeUrl.replace("{id}", id);
		if (table.options.type == table_type.bootstrapTreeTable) {
			$.operate.get(url);
		} else {
			var data = {
				"areacode" : areacode,
				"ids" : id
			};
			$.operate.submit(url, "post", "json", data);
		}
	});
};

/**
 * 批量删除
 */
var removeAll = function() {
	var rows = $.common.isEmpty(table.options.uniqueId) ? $.table
		.selectFirstColumns() : $.table
		.selectColumns(table.options.uniqueId);
	if (rows.length == 0) {
		$.modal.alertWarning("请至少选择一条记录");
		return;
	}
	$.modal.confirm("确认要删除选中的" + rows.length + "条数据吗?", function() {
		var url = table.options.removeUrl;
		var data = {
			"areacode" : areacode,
			"ids" : rows.join()
		};
		$.operate.submit(url, "post", "json", data);
	});
}
