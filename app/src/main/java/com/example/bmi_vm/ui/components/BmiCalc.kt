package com.example.bmi_vm.ui.components

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.bmi_vm.ui.viewmodel.BmiViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.bmi_vm.R


@SuppressLint("DefaultLocale")
@Composable
fun BmiCalc(modifier: Modifier = Modifier, bmiViewModel: BmiViewModel = viewModel()){
    Column(
        modifier=modifier.padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = stringResource(R.string.bmi_calculator),
            modifier = Modifier.padding(bottom = 16.dp)
        )
        OutlinedTextField(
            value=bmiViewModel.heightInput,
            onValueChange = {bmiViewModel.heightInput = it},
            label = {Text(text=stringResource(R.string.height))},
            singleLine = true,
            modifier = Modifier
                .padding(8.dp)
                .fillMaxWidth(),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            )
        )
        OutlinedTextField(
            value=bmiViewModel.weightInput,
            onValueChange = {bmiViewModel.weightInput = it},
            label = {Text(text=stringResource(R.string.weight))},
            singleLine = true,
            modifier = Modifier
                .padding(8.dp)
                .fillMaxWidth(),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            )
        )
        Text(
            text = stringResource(R.string.your_bmi_is, String.format(stringResource(R.string._1f), bmiViewModel.bmi))
        )
    }
}