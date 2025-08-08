package com.example.myapplication0807.data

import android.media.Image
import android.util.Printer

data class ProductEntity(
    val index: Int,
    val thumbnail: String,
    val title: String,
    val price: Int,
    val originalPrice: Int,
    val shipment: String,
    val reviewCount: Int,
    val reviewValue: Float
) {
    companion object {
        fun makeDummy() : ProductEntity {
            return ProductEntity(
                index = 1, thumbnail = "썸네일",
                title = "로얄캐닌 인도어 4kg 변냄새 감소",
                price = 59800,
                originalPrice = 65500,
                shipment = "대통령 배송",
                reviewCount = 22329,
                reviewValue = 4.8f
            )
        }
    }
}

data class MyProductEntity(
    val index: Int,
    val review: String,
    val image: String,
    val title: String,
    val price: Int,
    val originalPrice: Int,
    val percent: Int
) {
    companion object {
        fun myMakeDummy() : MyProductEntity {
            return MyProductEntity(
                index = 1,
                image = "추저씨",
                review = "리뷰 28",
                title = "하이브리드 맨즈 쇼츠",
                price = 12930,
                originalPrice = 49000,
                percent = 73
            )
        }
    }

}