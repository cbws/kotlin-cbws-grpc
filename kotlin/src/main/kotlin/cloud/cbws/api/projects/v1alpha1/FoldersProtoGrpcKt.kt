package cloud.cbws.api.projects.v1alpha1

import cloud.cbws.api.iam.policy.v1alpha1.GetPolicyRequest
import cloud.cbws.api.iam.policy.v1alpha1.Policy
import cloud.cbws.api.iam.policy.v1alpha1.SetPolicyRequest
import cloud.cbws.api.iam.policy.v1alpha1.TestPermissionsRequest
import cloud.cbws.api.iam.policy.v1alpha1.TestPermissionsResponse
import cloud.cbws.api.projects.v1alpha1.FoldersServiceGrpc.getServiceDescriptor
import com.google.longrunning.Operation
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
 * Holder for Kotlin coroutine-based client and server APIs for cbws.projects.v1alpha1.FoldersService.
 */
public object FoldersServiceGrpcKt {
  public const val SERVICE_NAME: String = FoldersServiceGrpc.SERVICE_NAME

  @JvmStatic
  public val serviceDescriptor: ServiceDescriptor
    get() = getServiceDescriptor()

  public val createFolderMethod: MethodDescriptor<CreateFolderRequest, Folder>
    @JvmStatic
    get() = FoldersServiceGrpc.getCreateFolderMethod()

  public val listFoldersMethod: MethodDescriptor<ListFoldersRequest, ListFoldersResponse>
    @JvmStatic
    get() = FoldersServiceGrpc.getListFoldersMethod()

  public val getFolderMethod: MethodDescriptor<GetFolderRequest, Folder>
    @JvmStatic
    get() = FoldersServiceGrpc.getGetFolderMethod()

  public val updateFolderMethod: MethodDescriptor<UpdateFolderRequest, Folder>
    @JvmStatic
    get() = FoldersServiceGrpc.getUpdateFolderMethod()

  public val moveFolderMethod: MethodDescriptor<MoveFolderRequest, Operation>
    @JvmStatic
    get() = FoldersServiceGrpc.getMoveFolderMethod()

  public val deleteFolderMethod: MethodDescriptor<DeleteFolderRequest, Operation>
    @JvmStatic
    get() = FoldersServiceGrpc.getDeleteFolderMethod()

  public val getPolicyMethod: MethodDescriptor<GetPolicyRequest, Policy>
    @JvmStatic
    get() = FoldersServiceGrpc.getGetPolicyMethod()

  public val setPolicyMethod: MethodDescriptor<SetPolicyRequest, Policy>
    @JvmStatic
    get() = FoldersServiceGrpc.getSetPolicyMethod()

  public val testPermissionsMethod:
      MethodDescriptor<TestPermissionsRequest, TestPermissionsResponse>
    @JvmStatic
    get() = FoldersServiceGrpc.getTestPermissionsMethod()

  /**
   * A stub for issuing RPCs to a(n) cbws.projects.v1alpha1.FoldersService service as suspending coroutines.
   */
  @StubFor(FoldersServiceGrpc::class)
  public class FoldersServiceCoroutineStub @JvmOverloads constructor(
    channel: Channel,
    callOptions: CallOptions = DEFAULT,
  ) : AbstractCoroutineStub<FoldersServiceCoroutineStub>(channel, callOptions) {
    override fun build(channel: Channel, callOptions: CallOptions): FoldersServiceCoroutineStub = FoldersServiceCoroutineStub(channel, callOptions)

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
    public suspend fun createFolder(request: CreateFolderRequest, headers: Metadata = Metadata()): Folder = unaryRpc(
      channel,
      FoldersServiceGrpc.getCreateFolderMethod(),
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
    public suspend fun listFolders(request: ListFoldersRequest, headers: Metadata = Metadata()): ListFoldersResponse = unaryRpc(
      channel,
      FoldersServiceGrpc.getListFoldersMethod(),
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
    public suspend fun getFolder(request: GetFolderRequest, headers: Metadata = Metadata()): Folder = unaryRpc(
      channel,
      FoldersServiceGrpc.getGetFolderMethod(),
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
    public suspend fun updateFolder(request: UpdateFolderRequest, headers: Metadata = Metadata()): Folder = unaryRpc(
      channel,
      FoldersServiceGrpc.getUpdateFolderMethod(),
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
    public suspend fun moveFolder(request: MoveFolderRequest, headers: Metadata = Metadata()): Operation = unaryRpc(
      channel,
      FoldersServiceGrpc.getMoveFolderMethod(),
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
    public suspend fun deleteFolder(request: DeleteFolderRequest, headers: Metadata = Metadata()): Operation = unaryRpc(
      channel,
      FoldersServiceGrpc.getDeleteFolderMethod(),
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
      FoldersServiceGrpc.getGetPolicyMethod(),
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
      FoldersServiceGrpc.getSetPolicyMethod(),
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
      FoldersServiceGrpc.getTestPermissionsMethod(),
      request,
      callOptions,
      headers
    )
  }

  /**
   * Skeletal implementation of the cbws.projects.v1alpha1.FoldersService service based on Kotlin coroutines.
   */
  public abstract class FoldersServiceCoroutineImplBase(
    coroutineContext: CoroutineContext = EmptyCoroutineContext,
  ) : AbstractCoroutineServerImpl(coroutineContext) {
    /**
     * Returns the response to an RPC for cbws.projects.v1alpha1.FoldersService.CreateFolder.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException], the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun createFolder(request: CreateFolderRequest): Folder = throw StatusException(UNIMPLEMENTED.withDescription("Method cbws.projects.v1alpha1.FoldersService.CreateFolder is unimplemented"))

    /**
     * Returns the response to an RPC for cbws.projects.v1alpha1.FoldersService.ListFolders.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException], the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun listFolders(request: ListFoldersRequest): ListFoldersResponse = throw StatusException(UNIMPLEMENTED.withDescription("Method cbws.projects.v1alpha1.FoldersService.ListFolders is unimplemented"))

    /**
     * Returns the response to an RPC for cbws.projects.v1alpha1.FoldersService.GetFolder.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException], the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun getFolder(request: GetFolderRequest): Folder = throw StatusException(UNIMPLEMENTED.withDescription("Method cbws.projects.v1alpha1.FoldersService.GetFolder is unimplemented"))

    /**
     * Returns the response to an RPC for cbws.projects.v1alpha1.FoldersService.UpdateFolder.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException], the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun updateFolder(request: UpdateFolderRequest): Folder = throw StatusException(UNIMPLEMENTED.withDescription("Method cbws.projects.v1alpha1.FoldersService.UpdateFolder is unimplemented"))

    /**
     * Returns the response to an RPC for cbws.projects.v1alpha1.FoldersService.MoveFolder.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException], the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun moveFolder(request: MoveFolderRequest): Operation = throw StatusException(UNIMPLEMENTED.withDescription("Method cbws.projects.v1alpha1.FoldersService.MoveFolder is unimplemented"))

    /**
     * Returns the response to an RPC for cbws.projects.v1alpha1.FoldersService.DeleteFolder.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException], the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun deleteFolder(request: DeleteFolderRequest): Operation = throw StatusException(UNIMPLEMENTED.withDescription("Method cbws.projects.v1alpha1.FoldersService.DeleteFolder is unimplemented"))

    /**
     * Returns the response to an RPC for cbws.projects.v1alpha1.FoldersService.GetPolicy.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException], the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun getPolicy(request: GetPolicyRequest): Policy = throw StatusException(UNIMPLEMENTED.withDescription("Method cbws.projects.v1alpha1.FoldersService.GetPolicy is unimplemented"))

    /**
     * Returns the response to an RPC for cbws.projects.v1alpha1.FoldersService.SetPolicy.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException], the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun setPolicy(request: SetPolicyRequest): Policy = throw StatusException(UNIMPLEMENTED.withDescription("Method cbws.projects.v1alpha1.FoldersService.SetPolicy is unimplemented"))

    /**
     * Returns the response to an RPC for cbws.projects.v1alpha1.FoldersService.TestPermissions.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException], the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun testPermissions(request: TestPermissionsRequest): TestPermissionsResponse = throw StatusException(UNIMPLEMENTED.withDescription("Method cbws.projects.v1alpha1.FoldersService.TestPermissions is unimplemented"))

    final override fun bindService(): ServerServiceDefinition = builder(getServiceDescriptor())
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = FoldersServiceGrpc.getCreateFolderMethod(),
      implementation = ::createFolder
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = FoldersServiceGrpc.getListFoldersMethod(),
      implementation = ::listFolders
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = FoldersServiceGrpc.getGetFolderMethod(),
      implementation = ::getFolder
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = FoldersServiceGrpc.getUpdateFolderMethod(),
      implementation = ::updateFolder
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = FoldersServiceGrpc.getMoveFolderMethod(),
      implementation = ::moveFolder
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = FoldersServiceGrpc.getDeleteFolderMethod(),
      implementation = ::deleteFolder
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = FoldersServiceGrpc.getGetPolicyMethod(),
      implementation = ::getPolicy
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = FoldersServiceGrpc.getSetPolicyMethod(),
      implementation = ::setPolicy
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = FoldersServiceGrpc.getTestPermissionsMethod(),
      implementation = ::testPermissions
    )).build()
  }
}
