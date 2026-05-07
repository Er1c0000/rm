$(function (){


    $("body").on("click",".cb-radio-box",function (){
        $(this).find("input[type='radio']").click();

    })
    $("body").on("click",".cb-radio-box input[type='radio']",function (e){
        e.stopPropagation();
    })


    $("body").on("click",".cb-check-box",function (){
        $(this).find("input[type='checkbox']").click();
    })
    $("body").on("click",".cb-check-box input[type='checkbox']",function (e){
        var checked =  $(this).is(':checked');
        if ($(this).parent().hasClass("cb-check-box-all")){

            $(this).parent().parent().find("input").prop("checked",checked);
        }else {

            if (checked){
                //计算长度
                var length = $(this).parent().parent().find("input").length;
                var checklength = $(this).parent().parent().find("input:checked").length;
                if(checklength == (length - 1)){
                    //全选
                    var $allinput = $(this).parent().parent().find(".cb-check-box-all input").prop("checked",checked);
                }
            }else {
                var $allinput = $(this).parent().parent().find(".cb-check-box-all input").prop("checked",checked);
            }
        }
        e.stopPropagation();
    })


    //全选
    $("body").on("click",".cb-check-box-all",function (){
        var checked =  $(this).find("input").is(':checked');
        $(this).parent().find("input").prop("checked",checked);
    })



});