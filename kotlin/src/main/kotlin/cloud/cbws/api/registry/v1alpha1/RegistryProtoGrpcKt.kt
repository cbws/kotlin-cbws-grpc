package cloud.cbws.api.registry.v1alpha1

import cloud.cbws.api.iam.policy.v1alpha1.GetPolicyRequest
import cloud.cbws.api.iam.policy.v1alpha1.Policy
import cloud.cbws.api.iam.policy.v1alpha1.SetPolicyRequest
import cloud.cbws.api.iam.policy.v1alpha1.TestPermissionsRequest
import cloud.cbws.api.iam.policy.v1alpha1.TestPermissionsResponse
import cloud.cbws.api.registry.v1alpha1.RegistryServiceGrpc.getServiceDescriptor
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
 * Holder for Kotlin coroutine-based client and server APIs for cbws.registry.v1alpha1.RegistryService.
 */
public object RegistryServiceGrpcKt {
  public const val SERVICE_NAME: String = RegistryServiceGrpc.SERVICE_NAME

  @JvmStatic
  public val serviceDescriptor: ServiceDescriptor
    get() = getServiceDescriptor()

  public val listRepositoriesMethod:
      MethodDescriptor<ListRepositoriesRequest, ListRepositoriesResponse>
    @JvmStatic
    get() = RegistryServiceGrpc.getListRepositoriesMethod()

  public val getRepositoryMethod: MethodDescriptor<GetRepositoryRequest, Repository>
    @JvmStatic
    get() = RegistryServiceGrpc.getGetRepositoryMethod()

  public val createRepositoryMethod: MethodDescriptor<CreateRepositoryRequest, Operation>
    @JvmStatic
    get() = RegistryServiceGrpc.getCreateRepositoryMethod()

  public val updateRepositoryMethod: MethodDescriptor<UpdateRepositoryRequest, Operation>
    @JvmStatic
    get() = RegistryServiceGrpc.getUpdateRepositoryMethod()

  public val deleteRepositoryMethod: MethodDescriptor<DeleteRepositoryRequest, Operation>
    @JvmStatic
    get() = RegistryServiceGrpc.getDeleteRepositoryMethod()

  public val getPolicyMethod: MethodDescriptor<GetPolicyRequest, Policy>
    @JvmStatic
    get() = RegistryServiceGrpc.getGetPolicyMethod()

  public val setPolicyMethod: MethodDescriptor<SetPolicyRequest, Policy>
    @JvmStatic
    get() = RegistryServiceGrpc.getSetPolicyMethod()

  public val testPermissionsMethod:
      MethodDescriptor<TestPermissionsRequest, TestPermissionsResponse>
    @JvmStatic
    get() = RegistryServiceGrpc.getTestPermissionsMethod()

  public val listImagesMethod: MethodDescriptor<ListImagesRequest, ListImagesResponse>
    @JvmStatic
    get() = RegistryServiceGrpc.getListImagesMethod()

  public val getImageMethod: MethodDescriptor<GetImageRequest, Image>
    @JvmStatic
    get() = RegistryServiceGrpc.getGetImageMethod()

  public val listManifestsMethod: MethodDescriptor<ListManifestsRequest, ListManifestsResponse>
    @JvmStatic
    get() = RegistryServiceGrpc.getListManifestsMethod()

  public val getManifestMethod: MethodDescriptor<GetManifestRequest, Manifest>
    @JvmStatic
    get() = RegistryServiceGrpc.getGetManifestMethod()

  /**
   * A stub for issuing RPCs to a(n) cbws.registry.v1alpha1.RegistryService service as suspending coroutines.
   */
  @StubFor(RegistryServiceGrpc::class)
  public class RegistryServiceCoroutineStub @JvmOverloads constructor(
    channel: Channel,
    callOptions: CallOptions = DEFAULT,
  ) : AbstractCoroutineStub<RegistryServiceCoroutineStub>(channel, callOptions) {
    override fun build(channel: Channel, callOptions: CallOptions): RegistryServiceCoroutineStub = RegistryServiceCoroutineStub(channel, callOptions)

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
    public suspend fun listRepositories(request: ListRepositoriesRequest, headers: Metadata = Metadata()): ListRepositoriesResponse = unaryRpc(
      channel,
      RegistryServiceGrpc.getListRepositoriesMethod(),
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
    public suspend fun getRepository(request: GetRepositoryRequest, headers: Metadata = Metadata()): Repository = unaryRpc(
      channel,
      RegistryServiceGrpc.getGetRepositoryMethod(),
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
    public suspend fun createRepository(request: CreateRepositoryRequest, headers: Metadata = Metadata()): Operation = unaryRpc(
      channel,
      RegistryServiceGrpc.getCreateRepositoryMethod(),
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
    public suspend fun updateRepository(request: UpdateRepositoryRequest, headers: Metadata = Metadata()): Operation = unaryRpc(
      channel,
      RegistryServiceGrpc.getUpdateRepositoryMethod(),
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
    public suspend fun deleteRepository(request: DeleteRepositoryRequest, headers: Metadata = Metadata()): Operation = unaryRpc(
      channel,
      RegistryServiceGrpc.getDeleteRepositoryMethod(),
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
      RegistryServiceGrpc.getGetPolicyMethod(),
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
      RegistryServiceGrpc.getSetPolicyMethod(),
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
      RegistryServiceGrpc.getTestPermissionsMethod(),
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
    public suspend fun listImages(request: ListImagesRequest, headers: Metadata = Metadata()): ListImagesResponse = unaryRpc(
      channel,
      RegistryServiceGrpc.getListImagesMethod(),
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
    public suspend fun getImage(request: GetImageRequest, headers: Metadata = Metadata()): Image = unaryRpc(
      channel,
      RegistryServiceGrpc.getGetImageMethod(),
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
    public suspend fun listManifests(request: ListManifestsRequest, headers: Metadata = Metadata()): ListManifestsResponse = unaryRpc(
      channel,
      RegistryServiceGrpc.getListManifestsMethod(),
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
    public suspend fun getManifest(request: GetManifestRequest, headers: Metadata = Metadata()): Manifest = unaryRpc(
      channel,
      RegistryServiceGrpc.getGetManifestMethod(),
      request,
      callOptions,
      headers
    )
  }

  /**
   * Skeletal implementation of the cbws.registry.v1alpha1.RegistryService service based on Kotlin coroutines.
   */
  public abstract class RegistryServiceCoroutineImplBase(
    coroutineContext: CoroutineContext = EmptyCoroutineContext,
  ) : AbstractCoroutineServerImpl(coroutineContext) {
    /**
     * Returns the response to an RPC for cbws.registry.v1alpha1.RegistryService.ListRepositories.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException], the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun listRepositories(request: ListRepositoriesRequest): ListRepositoriesResponse = throw StatusException(UNIMPLEMENTED.withDescription("Method cbws.registry.v1alpha1.RegistryService.ListRepositories is unimplemented"))

    /**
     * Returns the response to an RPC for cbws.registry.v1alpha1.RegistryService.GetRepository.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException], the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun getRepository(request: GetRepositoryRequest): Repository = throw StatusException(UNIMPLEMENTED.withDescription("Method cbws.registry.v1alpha1.RegistryService.GetRepository is unimplemented"))

    /**
     * Returns the response to an RPC for cbws.registry.v1alpha1.RegistryService.CreateRepository.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException], the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun createRepository(request: CreateRepositoryRequest): Operation = throw StatusException(UNIMPLEMENTED.withDescription("Method cbws.registry.v1alpha1.RegistryService.CreateRepository is unimplemented"))

    /**
     * Returns the response to an RPC for cbws.registry.v1alpha1.RegistryService.UpdateRepository.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException], the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun updateRepository(request: UpdateRepositoryRequest): Operation = throw StatusException(UNIMPLEMENTED.withDescription("Method cbws.registry.v1alpha1.RegistryService.UpdateRepository is unimplemented"))

    /**
     * Returns the response to an RPC for cbws.registry.v1alpha1.RegistryService.DeleteRepository.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException], the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun deleteRepository(request: DeleteRepositoryRequest): Operation = throw StatusException(UNIMPLEMENTED.withDescription("Method cbws.registry.v1alpha1.RegistryService.DeleteRepository is unimplemented"))

    /**
     * Returns the response to an RPC for cbws.registry.v1alpha1.RegistryService.GetPolicy.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException], the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun getPolicy(request: GetPolicyRequest): Policy = throw StatusException(UNIMPLEMENTED.withDescription("Method cbws.registry.v1alpha1.RegistryService.GetPolicy is unimplemented"))

    /**
     * Returns the response to an RPC for cbws.registry.v1alpha1.RegistryService.SetPolicy.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException], the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun setPolicy(request: SetPolicyRequest): Policy = throw StatusException(UNIMPLEMENTED.withDescription("Method cbws.registry.v1alpha1.RegistryService.SetPolicy is unimplemented"))

    /**
     * Returns the response to an RPC for cbws.registry.v1alpha1.RegistryService.TestPermissions.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException], the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun testPermissions(request: TestPermissionsRequest): TestPermissionsResponse = throw StatusException(UNIMPLEMENTED.withDescription("Method cbws.registry.v1alpha1.RegistryService.TestPermissions is unimplemented"))

    /**
     * Returns the response to an RPC for cbws.registry.v1alpha1.RegistryService.ListImages.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException], the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun listImages(request: ListImagesRequest): ListImagesResponse = throw StatusException(UNIMPLEMENTED.withDescription("Method cbws.registry.v1alpha1.RegistryService.ListImages is unimplemented"))

    /**
     * Returns the response to an RPC for cbws.registry.v1alpha1.RegistryService.GetImage.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException], the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun getImage(request: GetImageRequest): Image = throw StatusException(UNIMPLEMENTED.withDescription("Method cbws.registry.v1alpha1.RegistryService.GetImage is unimplemented"))

    /**
     * Returns the response to an RPC for cbws.registry.v1alpha1.RegistryService.ListManifests.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException], the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun listManifests(request: ListManifestsRequest): ListManifestsResponse = throw StatusException(UNIMPLEMENTED.withDescription("Method cbws.registry.v1alpha1.RegistryService.ListManifests is unimplemented"))

    /**
     * Returns the response to an RPC for cbws.registry.v1alpha1.RegistryService.GetManifest.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException], the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun getManifest(request: GetManifestRequest): Manifest = throw StatusException(UNIMPLEMENTED.withDescription("Method cbws.registry.v1alpha1.RegistryService.GetManifest is unimplemented"))

    final override fun bindService(): ServerServiceDefinition = builder(getServiceDescriptor())
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = RegistryServiceGrpc.getListRepositoriesMethod(),
      implementation = ::listRepositories
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = RegistryServiceGrpc.getGetRepositoryMethod(),
      implementation = ::getRepository
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = RegistryServiceGrpc.getCreateRepositoryMethod(),
      implementation = ::createRepository
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = RegistryServiceGrpc.getUpdateRepositoryMethod(),
      implementation = ::updateRepository
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = RegistryServiceGrpc.getDeleteRepositoryMethod(),
      implementation = ::deleteRepository
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = RegistryServiceGrpc.getGetPolicyMethod(),
      implementation = ::getPolicy
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = RegistryServiceGrpc.getSetPolicyMethod(),
      implementation = ::setPolicy
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = RegistryServiceGrpc.getTestPermissionsMethod(),
      implementation = ::testPermissions
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = RegistryServiceGrpc.getListImagesMethod(),
      implementation = ::listImages
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = RegistryServiceGrpc.getGetImageMethod(),
      implementation = ::getImage
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = RegistryServiceGrpc.getListManifestsMethod(),
      implementation = ::listManifests
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = RegistryServiceGrpc.getGetManifestMethod(),
      implementation = ::getManifest
    )).build()
  }
}
