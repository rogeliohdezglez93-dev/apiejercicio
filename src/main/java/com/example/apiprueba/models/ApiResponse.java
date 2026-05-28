package com.example.apiprueba.models;

public record ApiResponse<T>(String Message,boolean success,T data) {

}
