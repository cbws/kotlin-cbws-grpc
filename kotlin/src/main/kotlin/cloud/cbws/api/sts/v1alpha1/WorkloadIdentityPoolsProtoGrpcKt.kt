package cloud.cbws.api.sts.v1alpha1

import cloud.cbws.api.sts.v1alpha1.WorkloadIdentityPoolServiceGrpc.getServiceDescriptor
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
 * Holder for Kotlin coroutine-based client and server APIs for cbws.sts.v1alpha1.WorkloadIdentityPoolService.
 */
public object WorkloadIdentityPoolServiceGrpcKt {
  public const val SERVICE_NAME: String = WorkloadIdentityPoolServiceGrpc.SERVICE_NAME

  @JvmStatic
  public val serviceDescriptor: ServiceDescriptor
    get() = getServiceDescriptor()

  public val listWorkloadIdentityPoolsMethod:
      MethodDescriptor<ListWorkloadIdentityPoolsRequest, ListWorkloadIdentityPoolsResponse>
    @JvmStatic
    get() = WorkloadIdentityPoolServiceGrpc.getListWorkloadIdentityPoolsMethod()

  public val getWorkloadIdentityPoolMethod:
      MethodDescriptor<GetWorkloadIdentityPoolRequest, WorkloadIdentityPool>
    @JvmStatic
    get() = WorkloadIdentityPoolServiceGrpc.getGetWorkloadIdentityPoolMethod()

  public val createWorkloadIdentityPoolMethod:
      MethodDescriptor<CreateWorkloadIdentityPoolRequest, WorkloadIdentityPool>
    @JvmStatic
    get() = WorkloadIdentityPoolServiceGrpc.getCreateWorkloadIdentityPoolMethod()

  public val updateWorkloadIdentityPoolMethod:
      MethodDescriptor<UpdateWorkloadIdentityPoolRequest, WorkloadIdentityPool>
    @JvmStatic
    get() = WorkloadIdentityPoolServiceGrpc.getUpdateWorkloadIdentityPoolMethod()

  public val deleteWorkloadIdentityPoolMethod:
      MethodDescriptor<DeleteWorkloadIdentityPoolRequest, WorkloadIdentityPool>
    @JvmStatic
    get() = WorkloadIdentityPoolServiceGrpc.getDeleteWorkloadIdentityPoolMethod()

  public val undeleteWorkloadIdentityPoolMethod:
      MethodDescriptor<UndeleteWorkloadIdentityPoolRequest, WorkloadIdentityPool>
    @JvmStatic
    get() = WorkloadIdentityPoolServiceGrpc.getUndeleteWorkloadIdentityPoolMethod()

  public val listWorkloadIdentityProvidersMethod:
      MethodDescriptor<ListWorkloadIdentityProvidersRequest, ListWorkloadIdentityProvidersResponse>
    @JvmStatic
    get() = WorkloadIdentityPoolServiceGrpc.getListWorkloadIdentityProvidersMethod()

  public val getWorkloadIdentityProviderMethod:
      MethodDescriptor<GetWorkloadIdentityProviderRequest, WorkloadIdentityProvider>
    @JvmStatic
    get() = WorkloadIdentityPoolServiceGrpc.getGetWorkloadIdentityProviderMethod()

  public val createWorkloadIdentityProviderMethod:
      MethodDescriptor<CreateWorkloadIdentityProviderRequest, WorkloadIdentityProvider>
    @JvmStatic
    get() = WorkloadIdentityPoolServiceGrpc.getCreateWorkloadIdentityProviderMethod()

  public val updateWorkloadIdentityProviderMethod:
      MethodDescriptor<UpdateWorkloadIdentityProviderRequest, WorkloadIdentityProvider>
    @JvmStatic
    get() = WorkloadIdentityPoolServiceGrpc.getUpdateWorkloadIdentityProviderMethod()

  public val deleteWorkloadIdentityProviderMethod:
      MethodDescriptor<DeleteWorkloadIdentityProviderRequest, WorkloadIdentityProvider>
    @JvmStatic
    get() = WorkloadIdentityPoolServiceGrpc.getDeleteWorkloadIdentityProviderMethod()

  public val undeleteWorkloadIdentityProviderMethod:
      MethodDescriptor<UndeleteWorkloadIdentityProviderRequest, WorkloadIdentityProvider>
    @JvmStatic
    get() = WorkloadIdentityPoolServiceGrpc.getUndeleteWorkloadIdentityProviderMethod()

  /**
   * A stub for issuing RPCs to a(n) cbws.sts.v1alpha1.WorkloadIdentityPoolService service as suspending coroutines.
   */
  @StubFor(WorkloadIdentityPoolServiceGrpc::class)
  public class WorkloadIdentityPoolServiceCoroutineStub @JvmOverloads constructor(
    channel: Channel,
    callOptions: CallOptions = DEFAULT,
  ) : AbstractCoroutineStub<WorkloadIdentityPoolServiceCoroutineStub>(channel, callOptions) {
    override fun build(channel: Channel, callOptions: CallOptions): WorkloadIdentityPoolServiceCoroutineStub = WorkloadIdentityPoolServiceCoroutineStub(channel, callOptions)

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
    public suspend fun listWorkloadIdentityPools(request: ListWorkloadIdentityPoolsRequest, headers: Metadata = Metadata()): ListWorkloadIdentityPoolsResponse = unaryRpc(
      channel,
      WorkloadIdentityPoolServiceGrpc.getListWorkloadIdentityPoolsMethod(),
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
    public suspend fun getWorkloadIdentityPool(request: GetWorkloadIdentityPoolRequest, headers: Metadata = Metadata()): WorkloadIdentityPool = unaryRpc(
      channel,
      WorkloadIdentityPoolServiceGrpc.getGetWorkloadIdentityPoolMethod(),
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
    public suspend fun createWorkloadIdentityPool(request: CreateWorkloadIdentityPoolRequest, headers: Metadata = Metadata()): WorkloadIdentityPool = unaryRpc(
      channel,
      WorkloadIdentityPoolServiceGrpc.getCreateWorkloadIdentityPoolMethod(),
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
    public suspend fun updateWorkloadIdentityPool(request: UpdateWorkloadIdentityPoolRequest, headers: Metadata = Metadata()): WorkloadIdentityPool = unaryRpc(
      channel,
      WorkloadIdentityPoolServiceGrpc.getUpdateWorkloadIdentityPoolMethod(),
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
    public suspend fun deleteWorkloadIdentityPool(request: DeleteWorkloadIdentityPoolRequest, headers: Metadata = Metadata()): WorkloadIdentityPool = unaryRpc(
      channel,
      WorkloadIdentityPoolServiceGrpc.getDeleteWorkloadIdentityPoolMethod(),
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
    public suspend fun undeleteWorkloadIdentityPool(request: UndeleteWorkloadIdentityPoolRequest, headers: Metadata = Metadata()): WorkloadIdentityPool = unaryRpc(
      channel,
      WorkloadIdentityPoolServiceGrpc.getUndeleteWorkloadIdentityPoolMethod(),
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
    public suspend fun listWorkloadIdentityProviders(request: ListWorkloadIdentityProvidersRequest, headers: Metadata = Metadata()): ListWorkloadIdentityProvidersResponse = unaryRpc(
      channel,
      WorkloadIdentityPoolServiceGrpc.getListWorkloadIdentityProvidersMethod(),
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
    public suspend fun getWorkloadIdentityProvider(request: GetWorkloadIdentityProviderRequest, headers: Metadata = Metadata()): WorkloadIdentityProvider = unaryRpc(
      channel,
      WorkloadIdentityPoolServiceGrpc.getGetWorkloadIdentityProviderMethod(),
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
    public suspend fun createWorkloadIdentityProvider(request: CreateWorkloadIdentityProviderRequest, headers: Metadata = Metadata()): WorkloadIdentityProvider = unaryRpc(
      channel,
      WorkloadIdentityPoolServiceGrpc.getCreateWorkloadIdentityProviderMethod(),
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
    public suspend fun updateWorkloadIdentityProvider(request: UpdateWorkloadIdentityProviderRequest, headers: Metadata = Metadata()): WorkloadIdentityProvider = unaryRpc(
      channel,
      WorkloadIdentityPoolServiceGrpc.getUpdateWorkloadIdentityProviderMethod(),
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
    public suspend fun deleteWorkloadIdentityProvider(request: DeleteWorkloadIdentityProviderRequest, headers: Metadata = Metadata()): WorkloadIdentityProvider = unaryRpc(
      channel,
      WorkloadIdentityPoolServiceGrpc.getDeleteWorkloadIdentityProviderMethod(),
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
    public suspend fun undeleteWorkloadIdentityProvider(request: UndeleteWorkloadIdentityProviderRequest, headers: Metadata = Metadata()): WorkloadIdentityProvider = unaryRpc(
      channel,
      WorkloadIdentityPoolServiceGrpc.getUndeleteWorkloadIdentityProviderMethod(),
      request,
      callOptions,
      headers
    )
  }

  /**
   * Skeletal implementation of the cbws.sts.v1alpha1.WorkloadIdentityPoolService service based on Kotlin coroutines.
   */
  public abstract class WorkloadIdentityPoolServiceCoroutineImplBase(
    coroutineContext: CoroutineContext = EmptyCoroutineContext,
  ) : AbstractCoroutineServerImpl(coroutineContext) {
    /**
     * Returns the response to an RPC for cbws.sts.v1alpha1.WorkloadIdentityPoolService.ListWorkloadIdentityPools.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException], the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun listWorkloadIdentityPools(request: ListWorkloadIdentityPoolsRequest): ListWorkloadIdentityPoolsResponse = throw StatusException(UNIMPLEMENTED.withDescription("Method cbws.sts.v1alpha1.WorkloadIdentityPoolService.ListWorkloadIdentityPools is unimplemented"))

    /**
     * Returns the response to an RPC for cbws.sts.v1alpha1.WorkloadIdentityPoolService.GetWorkloadIdentityPool.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException], the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun getWorkloadIdentityPool(request: GetWorkloadIdentityPoolRequest): WorkloadIdentityPool = throw StatusException(UNIMPLEMENTED.withDescription("Method cbws.sts.v1alpha1.WorkloadIdentityPoolService.GetWorkloadIdentityPool is unimplemented"))

    /**
     * Returns the response to an RPC for cbws.sts.v1alpha1.WorkloadIdentityPoolService.CreateWorkloadIdentityPool.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException], the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun createWorkloadIdentityPool(request: CreateWorkloadIdentityPoolRequest): WorkloadIdentityPool = throw StatusException(UNIMPLEMENTED.withDescription("Method cbws.sts.v1alpha1.WorkloadIdentityPoolService.CreateWorkloadIdentityPool is unimplemented"))

    /**
     * Returns the response to an RPC for cbws.sts.v1alpha1.WorkloadIdentityPoolService.UpdateWorkloadIdentityPool.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException], the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun updateWorkloadIdentityPool(request: UpdateWorkloadIdentityPoolRequest): WorkloadIdentityPool = throw StatusException(UNIMPLEMENTED.withDescription("Method cbws.sts.v1alpha1.WorkloadIdentityPoolService.UpdateWorkloadIdentityPool is unimplemented"))

    /**
     * Returns the response to an RPC for cbws.sts.v1alpha1.WorkloadIdentityPoolService.DeleteWorkloadIdentityPool.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException], the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun deleteWorkloadIdentityPool(request: DeleteWorkloadIdentityPoolRequest): WorkloadIdentityPool = throw StatusException(UNIMPLEMENTED.withDescription("Method cbws.sts.v1alpha1.WorkloadIdentityPoolService.DeleteWorkloadIdentityPool is unimplemented"))

    /**
     * Returns the response to an RPC for cbws.sts.v1alpha1.WorkloadIdentityPoolService.UndeleteWorkloadIdentityPool.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException], the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun undeleteWorkloadIdentityPool(request: UndeleteWorkloadIdentityPoolRequest): WorkloadIdentityPool = throw StatusException(UNIMPLEMENTED.withDescription("Method cbws.sts.v1alpha1.WorkloadIdentityPoolService.UndeleteWorkloadIdentityPool is unimplemented"))

    /**
     * Returns the response to an RPC for cbws.sts.v1alpha1.WorkloadIdentityPoolService.ListWorkloadIdentityProviders.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException], the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun listWorkloadIdentityProviders(request: ListWorkloadIdentityProvidersRequest): ListWorkloadIdentityProvidersResponse = throw StatusException(UNIMPLEMENTED.withDescription("Method cbws.sts.v1alpha1.WorkloadIdentityPoolService.ListWorkloadIdentityProviders is unimplemented"))

    /**
     * Returns the response to an RPC for cbws.sts.v1alpha1.WorkloadIdentityPoolService.GetWorkloadIdentityProvider.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException], the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun getWorkloadIdentityProvider(request: GetWorkloadIdentityProviderRequest): WorkloadIdentityProvider = throw StatusException(UNIMPLEMENTED.withDescription("Method cbws.sts.v1alpha1.WorkloadIdentityPoolService.GetWorkloadIdentityProvider is unimplemented"))

    /**
     * Returns the response to an RPC for cbws.sts.v1alpha1.WorkloadIdentityPoolService.CreateWorkloadIdentityProvider.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException], the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun createWorkloadIdentityProvider(request: CreateWorkloadIdentityProviderRequest): WorkloadIdentityProvider = throw StatusException(UNIMPLEMENTED.withDescription("Method cbws.sts.v1alpha1.WorkloadIdentityPoolService.CreateWorkloadIdentityProvider is unimplemented"))

    /**
     * Returns the response to an RPC for cbws.sts.v1alpha1.WorkloadIdentityPoolService.UpdateWorkloadIdentityProvider.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException], the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun updateWorkloadIdentityProvider(request: UpdateWorkloadIdentityProviderRequest): WorkloadIdentityProvider = throw StatusException(UNIMPLEMENTED.withDescription("Method cbws.sts.v1alpha1.WorkloadIdentityPoolService.UpdateWorkloadIdentityProvider is unimplemented"))

    /**
     * Returns the response to an RPC for cbws.sts.v1alpha1.WorkloadIdentityPoolService.DeleteWorkloadIdentityProvider.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException], the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun deleteWorkloadIdentityProvider(request: DeleteWorkloadIdentityProviderRequest): WorkloadIdentityProvider = throw StatusException(UNIMPLEMENTED.withDescription("Method cbws.sts.v1alpha1.WorkloadIdentityPoolService.DeleteWorkloadIdentityProvider is unimplemented"))

    /**
     * Returns the response to an RPC for cbws.sts.v1alpha1.WorkloadIdentityPoolService.UndeleteWorkloadIdentityProvider.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException], the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun undeleteWorkloadIdentityProvider(request: UndeleteWorkloadIdentityProviderRequest): WorkloadIdentityProvider = throw StatusException(UNIMPLEMENTED.withDescription("Method cbws.sts.v1alpha1.WorkloadIdentityPoolService.UndeleteWorkloadIdentityProvider is unimplemented"))

    final override fun bindService(): ServerServiceDefinition = builder(getServiceDescriptor())
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = WorkloadIdentityPoolServiceGrpc.getListWorkloadIdentityPoolsMethod(),
      implementation = ::listWorkloadIdentityPools
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = WorkloadIdentityPoolServiceGrpc.getGetWorkloadIdentityPoolMethod(),
      implementation = ::getWorkloadIdentityPool
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = WorkloadIdentityPoolServiceGrpc.getCreateWorkloadIdentityPoolMethod(),
      implementation = ::createWorkloadIdentityPool
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = WorkloadIdentityPoolServiceGrpc.getUpdateWorkloadIdentityPoolMethod(),
      implementation = ::updateWorkloadIdentityPool
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = WorkloadIdentityPoolServiceGrpc.getDeleteWorkloadIdentityPoolMethod(),
      implementation = ::deleteWorkloadIdentityPool
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = WorkloadIdentityPoolServiceGrpc.getUndeleteWorkloadIdentityPoolMethod(),
      implementation = ::undeleteWorkloadIdentityPool
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = WorkloadIdentityPoolServiceGrpc.getListWorkloadIdentityProvidersMethod(),
      implementation = ::listWorkloadIdentityProviders
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = WorkloadIdentityPoolServiceGrpc.getGetWorkloadIdentityProviderMethod(),
      implementation = ::getWorkloadIdentityProvider
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = WorkloadIdentityPoolServiceGrpc.getCreateWorkloadIdentityProviderMethod(),
      implementation = ::createWorkloadIdentityProvider
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = WorkloadIdentityPoolServiceGrpc.getUpdateWorkloadIdentityProviderMethod(),
      implementation = ::updateWorkloadIdentityProvider
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = WorkloadIdentityPoolServiceGrpc.getDeleteWorkloadIdentityProviderMethod(),
      implementation = ::deleteWorkloadIdentityProvider
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = WorkloadIdentityPoolServiceGrpc.getUndeleteWorkloadIdentityProviderMethod(),
      implementation = ::undeleteWorkloadIdentityProvider
    )).build()
  }
}
