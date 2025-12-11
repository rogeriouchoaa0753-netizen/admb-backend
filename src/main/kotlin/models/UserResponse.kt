package admb.models

import kotlinx.serialization.Serializable

@Serializable
data class UserResponse(
    val id: Int,
    val nome: String,
    val sobrenome: String? = null,
    val email: String,
    val nomeCompleto: String? = null,
    val cpf: String? = null,
    val telefone: String? = null,
    val cep: String? = null,
    val endereco: String? = null,
    val estadoCivil: String? = null,
    val nomeConjuge: String? = null,
    val dataNascimento: Long? = null,
    val dataSacamento: Long? = null,
    val dataBatismo: Long? = null,
    val fotoPerfil: String? = null,
    val ocupacaoId: Int? = null,
    val igrejaId: Int? = null,
    val departamentoId: Int? = null,
    val perfilCompleto: Boolean = false,
    val isAdmin: Boolean = false,
    val createdAt: Long = 0L,
    val updatedAt: Long = 0L
)