package com.example.praktikum5.view

import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.example.praktikum5.R

@Composable
fun TampilData(
    onBackBtnClick : ()->Unit
){
    val items = listOf(
        Pair(first = stringResource(id = R.string.nama_lengkap),second = "Contoh Nama"),
        Pair(first = stringResource(id = R.string.jenis_kelamin), second = "Lainnya"),
        Pair(first = stringResource(id = "ALAMAT"), second = "Yogyakarta")
    )
    Scaffold {  }
}