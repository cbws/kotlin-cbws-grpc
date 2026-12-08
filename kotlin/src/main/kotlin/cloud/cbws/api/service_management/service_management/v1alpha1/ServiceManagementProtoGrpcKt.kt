package cloud.cbws.api.service_management.service_management.v1alpha1

import cloud.cbws.api.iam.policy.v1alpha1.GetPolicyRequest
import cloud.cbws.api.iam.policy.v1alpha1.Policy
import cloud.cbws.api.iam.policy.v1alpha1.SetPolicyRequest
import cloud.cbws.api.iam.policy.v1alpha1.TestPermissionsRequest
import cloud.cbws.api.iam.policy.v1alpha1.TestPermissionsResponse
import cloud.cbws.api.service_management.service_management.v1alpha1.ServiceManagementServiceGrpc.getServiceDescriptor
import com.google.protobuf.Empty
import io.grpc.CallOptions
import io.grpc.CallOptions.DEFAULT
import io.grpc.Channel
import io.grpc.Metadata
import io.grpc.MethodDescriptor
import io.grpc.ServerServiceDefinition
import io.grpc.ServerServiceDefinition.builder
import io.grpc.ServiceDescriptor
import io.grpc.Status.UNIMPLEMENTED
import io.grpc.StatusException
import io.grpc.kotlin.AbstractCoroutineServerImpl
import io.grpc.kotlin.AbstractCoroutineStub
import io.grpc.kotlin.ClientCalls.unaryRpc
import io.grpc.kotlin.ServerCalls.unaryServerMethodDefinition
import io.grpc.kotlin.StubFor
import kotlin.String
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.EmptyCoroutineContext
import kotlin.jvm.JvmOverloads
import kotlin.jvm.JvmStatic

/**
 * Holder for Kotlin coroutine-based client and server APIs for cbws.service_management.service_management.v1alpha1.ServiceManagementService.
 */
public object ServiceManagementServiceGrpcKt {
  public const val SERVICE_NAME: String = ServiceManagementServiceGrpc.SERVICE_NAME

  @JvmStatic
  public val serviceDescriptor: ServiceDescriptor
    get() = getServiceDescriptor()

  public val createServiceMethod: MethodDescriptor<CreateServiceRequest, Service>
    @JvmStatic
    get() = ServiceManagementServiceGrpc.getCreateServiceMethod()

  public val getServiceMethod: MethodDescriptor<GetServiceRequest, Service>
    @JvmStatic
    get() = ServiceManagementServiceGrpc.getGetServiceMethod()

  public val listServicesMethod: MethodDescriptor<ListServicesRequest, ListServicesResponse>
    @JvmStatic
    get() = ServiceManagementServiceGrpc.getListServicesMethod()

  public val listServiceConsumersMethod:
      MethodDescriptor<ListServiceConsumersRequest, ListServiceConsumersResponse>
    @JvmStatic
    get() = ServiceManagementServiceGrpc.getListServiceConsumersMethod()

  public val updateServiceMethod: MethodDescriptor<UpdateServiceRequest, Service>
    @JvmStatic
    get() = ServiceManagementServiceGrpc.getUpdateServiceMethod()

  public val deleteServiceMethod: MethodDescriptor<DeleteServiceRequest, Empty>
    @JvmStatic
    get() = ServiceManagementServiceGrpc.getDeleteServiceMethod()

  public val createServiceConfigMethod: MethodDescriptor<CreateServiceConfigRequest, ServiceConfig>
    @JvmStatic
    get() = ServiceManagementServiceGrpc.getCreateServiceConfigMethod()

  public val getServiceConfigMethod: MethodDescriptor<GetServiceConfigRequest, ServiceConfig>
    @JvmStatic
    get() = ServiceManagementServiceGrpc.getGetServiceConfigMethod()

  public val listServiceConfigsMethod:
      MethodDescriptor<ListServiceConfigsRequest, ListServiceConfigsResponse>
    @JvmStatic
    get() = ServiceManagementServiceGrpc.getListServiceConfigsMethod()

  public val getPolicyMethod: MethodDescriptor<GetPolicyRequest, Policy>
    @JvmStatic
    get() = ServiceManagementServiceGrpc.getGetPolicyMethod()

  public val setPolicyMethod: MethodDescriptor<SetPolicyRequest, Policy>
    @JvmStatic
    get() = ServiceManagementServiceGrpc.getSetPolicyMethod()

  public val testPermissionsMethod:
      MethodDescriptor<TestPermissionsRequest, TestPermissionsResponse>
    @JvmStatic
    get() = ServiceManagementServiceGrpc.getTestPermissionsMethod()

  /**
   * A stub for issuing RPCs to a(n) cbws.service_management.service_management.v1alpha1.ServiceManagementService service as suspending coroutines.
   */
  @StubFor(ServiceManagementServiceGrpc::class)
  public class ServiceManagementServiceCoroutineStub @JvmOverloads constructor(
    channel: Channel,
    callOptions: CallOptions = DEFAULT,
  ) : AbstractCoroutineStub<ServiceManagementServiceCoroutineStub>(channel, callOptions) {
    override fun build(channel: Channel, callOptions: CallOptions): ServiceManagementServiceCoroutineStub = ServiceManagementServiceCoroutineStub(channel, callOptions)

    /**
     * Executes this RPC and returns the response message, suspending until the RPC completes
     * with [`Status.OK`][io.grpc.Status].  If the RPC completes with another status, a corresponding
     * [StatusException] is thrown.  If this coroutine is cancelled, the RPC is also cancelled
     * with the corresponding exception as a cause.
     *
     * @param request The request message to send to the server.
     *
     * @param headers Metadata to attach to the request.  Most users will not need this.
     *
     * @return The single response from the server.
     */
    public suspend fun createService(request: CreateServiceRequest, headers: Metadata = Metadata()): Service = unaryRpc(
      channel,
      ServiceManagementServiceGrpc.getCreateServiceMethod(),
      request,
      callOptions,
      headers
    )

    /**
     * Executes this RPC and returns the response message, suspending until the RPC completes
     * with [`Status.OK`][io.grpc.Status].  If the RPC completes with another status, a corresponding
     * [StatusException] is thrown.  If this coroutine is cancelled, the RPC is also cancelled
     * with the corresponding exception as a cause.
     *
     * @param request The request message to send to the server.
     *
     * @param headers Metadata to attach to the request.  Most users will not need this.
     *
     * @return The single response from the server.
     */
    public suspend fun getService(request: GetServiceRequest, headers: Metadata = Metadata()): Service = unaryRpc(
      channel,
      ServiceManagementServiceGrpc.getGetServiceMethod(),
      request,
      callOptions,
      headers
    )

    /**
     * Executes this RPC and returns the response message, suspending until the RPC completes
     * with [`Status.OK`][io.grpc.Status].  If the RPC completes with another status, a corresponding
     * [StatusException] is thrown.  If this coroutine is cancelled, the RPC is also cancelled
     * with the corresponding exception as a cause.
     *
     * @param request The request message to send to the server.
     *
     * @param headers Metadata to attach to the request.  Most users will not need this.
     *
     * @return The single response from the server.
     */
    public suspend fun listServices(request: ListServicesRequest, headers: Metadata = Metadata()): ListServicesResponse = unaryRpc(
      channel,
      ServiceManagementServiceGrpc.getListServicesMethod(),
      request,
      callOptions,
      headers
    )

    /**
     * Executes this RPC and returns the response message, suspending until the RPC completes
     * with [`Status.OK`][io.grpc.Status].  If the RPC completes with another status, a corresponding
     * [StatusException] is thrown.  If this coroutine is cancelled, the RPC is also cancelled
     * with the corresponding exception as a cause.
     *
     * @param request The request message to send to the server.
     *
     * @param headers Metadata to attach to the request.  Most users will not need this.
     *
     * @return The single response from the server.
     */
    public suspend fun listServiceConsumers(request: ListServiceConsumersRequest, headers: Metadata = Metadata()): ListServiceConsumersResponse = unaryRpc(
      channel,
      ServiceManagementServiceGrpc.getListServiceConsumersMethod(),
      request,
      callOptions,
      headers
    )

    /**
     * Executes this RPC and returns the response message, suspending until the RPC completes
     * with [`Status.OK`][io.grpc.Status].  If the RPC completes with another status, a corresponding
     * [StatusException] is thrown.  If this coroutine is cancelled, the RPC is also cancelled
     * with the corresponding exception as a cause.
     *
     * @param request The request message to send to the server.
     *
     * @param headers Metadata to attach to the request.  Most users will not need this.
     *
     * @return The single response from the server.
     */
    public suspend fun updateService(request: UpdateServiceRequest, headers: Metadata = Metadata()): Service = unaryRpc(
      channel,
      ServiceManagementServiceGrpc.getUpdateServiceMethod(),
      request,
      callOptions,
      headers
    )

    /**
     * Executes this RPC and returns the response message, suspending until the RPC completes
     * with [`Status.OK`][io.grpc.Status].  If the RPC completes with another status, a corresponding
     * [StatusException] is thrown.  If this coroutine is cancelled, the RPC is also cancelled
     * with the corresponding exception as a cause.
     *
     * @param request The request message to send to the server.
     *
     * @param headers Metadata to attach to the request.  Most users will not need this.
     *
     * @return The single response from the server.
     */
    public suspend fun deleteService(request: DeleteServiceRequest, headers: Metadata = Metadata()): Empty = unaryRpc(
      channel,
      ServiceManagementServiceGrpc.getDeleteServiceMethod(),
      request,
      callOptions,
      headers
    )

    /**
     * Executes this RPC and returns the response message, suspending until the RPC completes
     * with [`Status.OK`][io.grpc.Status].  If the RPC completes with another status, a corresponding
     * [StatusException] is thrown.  If this coroutine is cancelled, the RPC is also cancelled
     * with the corresponding exception as a cause.
     *
     * @param request The request message to send to the server.
     *
     * @param headers Metadata to attach to the request.  Most users will not need this.
     *
     * @return The single response from the server.
     */
    public suspend fun createServiceConfig(request: CreateServiceConfigRequest, headers: Metadata = Metadata()): ServiceConfig = unaryRpc(
      channel,
      ServiceManagementServiceGrpc.getCreateServiceConfigMethod(),
      request,
      callOptions,
      headers
    )

    /**
     * Executes this RPC and returns the response message, suspending until the RPC completes
     * with [`Status.OK`][io.grpc.Status].  If the RPC completes with another status, a corresponding
     * [StatusException] is thrown.  If this coroutine is cancelled, the RPC is also cancelled
     * with the corresponding exception as a cause.
     *
     * @param request The request message to send to the server.
     *
     * @param headers Metadata to attach to the request.  Most users will not need this.
     *
     * @return The single response from the server.
     */
    public suspend fun getServiceConfig(request: GetServiceConfigRequest, headers: Metadata = Metadata()): ServiceConfig = unaryRpc(
      channel,
      ServiceManagementServiceGrpc.getGetServiceConfigMethod(),
      request,
      callOptions,
      headers
    )

    /**
     * Executes this RPC and returns the response message, suspending until the RPC completes
     * with [`Status.OK`][io.grpc.Status].  If the RPC completes with another status, a corresponding
     * [StatusException] is thrown.  If this coroutine is cancelled, the RPC is also cancelled
     * with the corresponding exception as a cause.
     *
     * @param request The request message to send to the server.
     *
     * @param headers Metadata to attach to the request.  Most users will not need this.
     *
     * @return The single response from the server.
     */
    public suspend fun listServiceConfigs(request: ListServiceConfigsRequest, headers: Metadata = Metadata()): ListServiceConfigsResponse = unaryRpc(
      channel,
      ServiceManagementServiceGrpc.getListServiceConfigsMethod(),
      request,
      callOptions,
      headers
    )

    /**
     * Executes this RPC and returns the response message, suspending until the RPC completes
     * with [`Status.OK`][io.grpc.Status].  If the RPC completes with another status, a corresponding
     * [StatusException] is thrown.  If this coroutine is cancelled, the RPC is also cancelled
     * with the corresponding exception as a cause.
     *
     * @param request The request message to send to the server.
     *
     * @param headers Metadata to attach to the request.  Most users will not need this.
     *
     * @return The single response from the server.
     */
    public suspend fun getPolicy(request: GetPolicyRequest, headers: Metadata = Metadata()): Policy = unaryRpc(
      channel,
      ServiceManagementServiceGrpc.getGetPolicyMethod(),
      request,
      callOptions,
      headers
    )

    /**
     * Executes this RPC and returns the response message, suspending until the RPC completes
     * with [`Status.OK`][io.grpc.Status].  If the RPC completes with another status, a corresponding
     * [StatusException] is thrown.  If this coroutine is cancelled, the RPC is also cancelled
     * with the corresponding exception as a cause.
     *
     * @param request The request message to send to the server.
     *
     * @param headers Metadata to attach to the request.  Most users will not need this.
     *
     * @return The single response from the server.
     */
    public suspend fun setPolicy(request: SetPolicyRequest, headers: Metadata = Metadata()): Policy = unaryRpc(
      channel,
      ServiceManagementServiceGrpc.getSetPolicyMethod(),
      request,
      callOptions,
      headers
    )

    /**
     * Executes this RPC and returns the response message, suspending until the RPC completes
     * with [`Status.OK`][io.grpc.Status].  If the RPC completes with another status, a corresponding
     * [StatusException] is thrown.  If this coroutine is cancelled, the RPC is also cancelled
     * with the corresponding exception as a cause.
     *
     * @param request The request message to send to the server.
     *
     * @param headers Metadata to attach to the request.  Most users will not need this.
     *
     * @return The single response from the server.
     */
    public suspend fun testPermissions(request: TestPermissionsRequest, headers: Metadata = Metadata()): TestPermissionsResponse = unaryRpc(
      channel,
      ServiceManagementServiceGrpc.getTestPermissionsMethod(),
      request,
      callOptions,
      headers
    )
  }

  /**
   * Skeletal implementation of the cbws.service_management.service_management.v1alpha1.ServiceManagementService service based on Kotlin coroutines.
   */
  public abstract class ServiceManagementServiceCoroutineImplBase(
    coroutineContext: CoroutineContext = EmptyCoroutineContext,
  ) : AbstractCoroutineServerImpl(coroutineContext) {
    /**
     * Returns the response to an RPC for cbws.service_management.service_management.v1alpha1.ServiceManagementService.CreateService.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException], the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun createService(request: CreateServiceRequest): Service = throw StatusException(UNIMPLEMENTED.withDescription("Method cbws.service_management.service_management.v1alpha1.ServiceManagementService.CreateService is unimplemented"))

    /**
     * Returns the response to an RPC for cbws.service_management.service_management.v1alpha1.ServiceManagementService.GetService.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException], the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun getService(request: GetServiceRequest): Service = throw StatusException(UNIMPLEMENTED.withDescription("Method cbws.service_management.service_management.v1alpha1.ServiceManagementService.GetService is unimplemented"))

    /**
     * Returns the response to an RPC for cbws.service_management.service_management.v1alpha1.ServiceManagementService.ListServices.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException], the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun listServices(request: ListServicesRequest): ListServicesResponse = throw StatusException(UNIMPLEMENTED.withDescription("Method cbws.service_management.service_management.v1alpha1.ServiceManagementService.ListServices is unimplemented"))

    /**
     * Returns the response to an RPC for cbws.service_management.service_management.v1alpha1.ServiceManagementService.ListServiceConsumers.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException], the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun listServiceConsumers(request: ListServiceConsumersRequest): ListServiceConsumersResponse = throw StatusException(UNIMPLEMENTED.withDescription("Method cbws.service_management.service_management.v1alpha1.ServiceManagementService.ListServiceConsumers is unimplemented"))

    /**
     * Returns the response to an RPC for cbws.service_management.service_management.v1alpha1.ServiceManagementService.UpdateService.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException], the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun updateService(request: UpdateServiceRequest): Service = throw StatusException(UNIMPLEMENTED.withDescription("Method cbws.service_management.service_management.v1alpha1.ServiceManagementService.UpdateService is unimplemented"))

    /**
     * Returns the response to an RPC for cbws.service_management.service_management.v1alpha1.ServiceManagementService.DeleteService.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException], the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun deleteService(request: DeleteServiceRequest): Empty = throw StatusException(UNIMPLEMENTED.withDescription("Method cbws.service_management.service_management.v1alpha1.ServiceManagementService.DeleteService is unimplemented"))

    /**
     * Returns the response to an RPC for cbws.service_management.service_management.v1alpha1.ServiceManagementService.CreateServiceConfig.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException], the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun createServiceConfig(request: CreateServiceConfigRequest): ServiceConfig = throw StatusException(UNIMPLEMENTED.withDescription("Method cbws.service_management.service_management.v1alpha1.ServiceManagementService.CreateServiceConfig is unimplemented"))

    /**
     * Returns the response to an RPC for cbws.service_management.service_management.v1alpha1.ServiceManagementService.GetServiceConfig.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException], the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun getServiceConfig(request: GetServiceConfigRequest): ServiceConfig = throw StatusException(UNIMPLEMENTED.withDescription("Method cbws.service_management.service_management.v1alpha1.ServiceManagementService.GetServiceConfig is unimplemented"))

    /**
     * Returns the response to an RPC for cbws.service_management.service_management.v1alpha1.ServiceManagementService.ListServiceConfigs.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException], the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun listServiceConfigs(request: ListServiceConfigsRequest): ListServiceConfigsResponse = throw StatusException(UNIMPLEMENTED.withDescription("Method cbws.service_management.service_management.v1alpha1.ServiceManagementService.ListServiceConfigs is unimplemented"))

    /**
     * Returns the response to an RPC for cbws.service_management.service_management.v1alpha1.ServiceManagementService.GetPolicy.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException], the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun getPolicy(request: GetPolicyRequest): Policy = throw StatusException(UNIMPLEMENTED.withDescription("Method cbws.service_management.service_management.v1alpha1.ServiceManagementService.GetPolicy is unimplemented"))

    /**
     * Returns the response to an RPC for cbws.service_management.service_management.v1alpha1.ServiceManagementService.SetPolicy.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException], the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun setPolicy(request: SetPolicyRequest): Policy = throw StatusException(UNIMPLEMENTED.withDescription("Method cbws.service_management.service_management.v1alpha1.ServiceManagementService.SetPolicy is unimplemented"))

    /**
     * Returns the response to an RPC for cbws.service_management.service_management.v1alpha1.ServiceManagementService.TestPermissions.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException], the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun testPermissions(request: TestPermissionsRequest): TestPermissionsResponse = throw StatusException(UNIMPLEMENTED.withDescription("Method cbws.service_management.service_management.v1alpha1.ServiceManagementService.TestPermissions is unimplemented"))

    final override fun bindService(): ServerServiceDefinition = builder(getServiceDescriptor())
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = ServiceManagementServiceGrpc.getCreateServiceMethod(),
      implementation = ::createService
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = ServiceManagementServiceGrpc.getGetServiceMethod(),
      implementation = ::getService
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = ServiceManagementServiceGrpc.getListServicesMethod(),
      implementation = ::listServices
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = ServiceManagementServiceGrpc.getListServiceConsumersMethod(),
      implementation = ::listServiceConsumers
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = ServiceManagementServiceGrpc.getUpdateServiceMethod(),
      implementation = ::updateService
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = ServiceManagementServiceGrpc.getDeleteServiceMethod(),
      implementation = ::deleteService
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = ServiceManagementServiceGrpc.getCreateServiceConfigMethod(),
      implementation = ::createServiceConfig
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = ServiceManagementServiceGrpc.getGetServiceConfigMethod(),
      implementation = ::getServiceConfig
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = ServiceManagementServiceGrpc.getListServiceConfigsMethod(),
      implementation = ::listServiceConfigs
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = ServiceManagementServiceGrpc.getGetPolicyMethod(),
      implementation = ::getPolicy
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = ServiceManagementServiceGrpc.getSetPolicyMethod(),
      implementation = ::setPolicy
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = ServiceManagementServiceGrpc.getTestPermissionsMethod(),
      implementation = ::testPermissions
    )).build()
  }
}
