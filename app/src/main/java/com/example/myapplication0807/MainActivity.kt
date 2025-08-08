package com.example.myapplication0807

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.myapplication0807.data.MyProductEntity
import com.example.myapplication0807.data.ProductEntity
import com.example.myapplication0807.ui.components.ButtonType
import com.example.myapplication0807.ui.components.MyClickComponents
import com.example.myapplication0807.ui.components.MyStateButton
//import com.example.myapplication0807.ui.components.PlusClick
import com.example.myapplication0807.ui.components.Refactoring
import com.example.myapplication0807.ui.theme.MyApplication0807Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplication0807Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Column(modifier = Modifier
                        .padding(innerPadding)
                    ) {

                        var countValue = remember { mutableStateOf(1) }
                        var priceValue = remember { mutableStateOf(12930) }

                        Refactoring(count = countValue.value, price = priceValue.value,
                            onClick = {
                                when(it) {
                                MyStateButton.Save -> {
                                    Log.d("버튼 Save", "Save 버튼 눌림")

                                }
                                MyStateButton.Favorite -> {
                                    Log.d("버튼 Favorite", "Favorite 버튼 눌림")
                                }
                                MyStateButton.Plus -> {
                                    Log.d("버튼 Plus", "Plus 버튼 눌림")
                                    countValue.value += 1
                                    priceValue.value += 12930
                                }
                                MyStateButton.Minus -> {
                                    Log.d("버튼 Minus", "Minus 버튼 눌림")
                                    countValue.value -= 1
                                    priceValue.value -= 12930
                                }
                            }
                            }
                        )
                    }

//                    Column(modifier = Modifier.padding(innerPadding)
//                    ) {
//                        Greeting("클릭 1번",
//                            onAClick = {Log.d("클릭 A", "A 클릭 됨")},
//                            onBClick = {Log.d("클릭 B", "B 클릭 됨")},
//                        )
//
//                    }
//                    MyClickComponents(modifier = Modifier
//                        .padding(innerPadding),
//                        onClick = {
//                            when(it) {
//                                ButtonType.Plus -> {
//                                    Log.d("플러스 버튼", "플러스 버튼 눌림")
//                                }
//                                ButtonType.Minus -> {
//                                    Log.d("마이너스 버튼", "마이너스 버튼 눌림")
//                                }
//                                ButtonType.Reset -> {
//                                    Log.d("초기화 버튼", "초기화 버튼 눌림")
//                                }
//                            }
//                        }
//
//                    )

                }
            }
        }
    }
}

@Composable
fun Greeting(text: String, onAClick: () -> Unit, onBClick: () -> Unit, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .background(Color.LightGray)
    ) {
        Text(text = "A $text", modifier = modifier
            .clickable(onClick = {onAClick.invoke()})
            .background(Color.Yellow)
            .size(100.dp)
        )
        Text(text = "B $text", modifier = modifier
            .clickable(onClick = {onBClick.invoke()})
            .background(Color.Green)
            .size(100.dp)
        )
    }
}
//
////@Preview(showBackground = true)
//@Composable
//fun ProductComponent(entity: ProductEntity = ProductEntity.makeDummy(), modifier: Modifier = Modifier, onClick: () -> Unit) {
//    Row(
//        modifier = modifier
//            .height(100.dp)
//            .fillMaxWidth()
//            .background(Color.White)
//    ) {
//        Text("그림", modifier = Modifier.background(Color.Yellow).fillMaxHeight().width(80.dp))
//        Column(
//            modifier = Modifier.background(Color.LightGray).weight(1f).fillMaxHeight()
//
//        ) {
//            Text(entity.title, modifier = Modifier
//                .clickable(onClick = {
//                    onClick.invoke()
//                    }
//                )
//            )
//            Row(
//
//            ) {
//                Text("${entity.price}원")
//                Text("${entity.originalPrice}원")
//            }
//            Text(entity.shipment)
//            Row(
//
//            ) {
//                Text("별점 ${entity.reviewValue} 점")
//                Text(" (${entity.reviewCount})")
//            }
//        }
//
//        Text("좋아요", modifier = Modifier.background(Color.Green).fillMaxHeight())
//    }
//}
//
////@Preview(showBackground = true)
//@Composable
//fun MyMission(option: MyProductEntity = MyProductEntity.myMakeDummy()) {
//    Column(
//        modifier = Modifier
//            .width(200.dp)
//            .height(400.dp)
//    ) {
//
//    }
//}