package com.example.catalogviewerapp

interface Mapper<F,T> {

    fun mapFrom(from:F):T

}