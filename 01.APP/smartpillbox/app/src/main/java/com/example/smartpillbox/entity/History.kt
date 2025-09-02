package com.example.smartpillbox.entity

data class History(
    var hid: Int? = null,
    var type: Int? = null, // 0为体温 1为用药时间
    var num : String? = null, // 用药量
    var createDateTime: String? = null
)
