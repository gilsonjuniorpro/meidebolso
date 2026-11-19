package com.meidebolso.core.service.domain
sealed class ServiceError:Exception(){class Unavailable(override val message:String="Service catalog unavailable"):ServiceError()}
