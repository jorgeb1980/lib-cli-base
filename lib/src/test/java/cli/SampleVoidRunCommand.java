package cli;

import cli.annotations.Command;
import cli.annotations.Parameter;
import cli.annotations.Run;

import java.nio.file.Path;

@Command(
    command="void-run",
    description="test void run"
)
public class SampleVoidRunCommand {

    @Parameter(
        description = "If set, it will just simulate the run and report what would have been the results.",
        longName = "dry-run"
    )
    private Boolean dryRun = false;

    @Run
    public void run(Path cwd) {
        System.out.println(cwd);
        System.out.println(dryRun);
    }
}
