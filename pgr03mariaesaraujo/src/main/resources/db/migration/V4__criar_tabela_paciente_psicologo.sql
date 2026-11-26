/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/SQLTemplate.sql to edit this template
 */
/**
 * Author:  guest
 * Created: Nov 25, 2026
 */

CREATE TABLE paciente (
    cpf varchar(255) NOT NULL,
    data_nascimento varchar(255) NOT NULL,
    email varchar(255) NOT NULL,
    genero varchar(255) NOT NULL,
    login varchar(255) NOT NULL,
    senha varchar(255) NOT NULL,
    telefone varchar(255),
    nome varchar(255),
    CONSTRAINT pacientes_pk PRIMARY KEY (cpf),
    CONSTRAINT pacientes_login_unique UNIQUE (login)
);

CREATE TABLE psicologo (
    cpf varchar(255) NOT NULL,
    data_nascimento varchar(255) NOT NULL,
    email varchar(255) NOT NULL,
    genero varchar(255) NOT NULL,
    login varchar(255) NOT NULL,
    senha varchar(255) NOT NULL,
    telefone varchar(255),
    nome varchar(255),
    crp varchar(255) NOT NULL,
    CONSTRAINT psicologos_pk PRIMARY KEY (cpf),
    CONSTRAINT psicologos_login_unique UNIQUE (login)
);