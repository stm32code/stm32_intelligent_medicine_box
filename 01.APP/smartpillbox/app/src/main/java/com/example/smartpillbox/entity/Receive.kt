package com.example.smartpillbox.entity

data class Receive(
    var log: String? = null,// 经度
    var lat: String? = null, // 纬度
    var temp: String? = null,// 人体温度，30s记录一次
    var wight: String? = null,//是否有物体（小于5为无）
    var call: String? = null,//拨打紧急联系人
    var box: String? = null // 药箱开关检测，打开后记录一次用药时间
)
