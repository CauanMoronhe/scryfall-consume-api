package com.estudos_api.scryfall_mtg_consume.service;

public interface IDataConvert {
    <T> T obtainData(String json, Class<T> classe);
}
